package com.exemplo.logistictrack.trackingservice.service;

import com.exemplo.logistictrack.trackingservice.entity.TrackingHistory;
import com.exemplo.logistictrack.trackingservice.repository.TrackingRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class TrackingEventConsumer {

    private final TrackingRepository trackingRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Ouve tanto a criação do pedido quanto as atualizações do entregador
    @KafkaListener(topics = {"order-created", "delivery-updated"}, groupId = "tracking-group")
    public void processarEventosLogistica(String mensagem) {
        try {
            Map<?, ?> dados = objectMapper.readValue(mensagem, Map.class);
            Long orderId = Long.valueOf(dados.get("orderId").toString());
            String status = dados.get("status").toString();

            // Busca histórico existente ou cria um novo se for o primeiro evento
            TrackingHistory history = trackingRepository.findByOrderId(orderId)
                    .orElseGet(() -> TrackingHistory.builder().orderId(orderId).build());

            // Adiciona a nova linha do tempo de forma flexível no MongoDB
            history.getPassos().add(new TrackingHistory.LogEvento(
                    "O pedido mudou de estado para: " + status, 
                    LocalDateTime.now()
            ));

            trackingRepository.save(history);
            System.out.println("Histórico atualizado no MongoDB para o Pedido ID: " + orderId);

        } catch (Exception e) {
            System.err.println("Erro ao processar tracking: " + e.getMessage());
        }
    }
}