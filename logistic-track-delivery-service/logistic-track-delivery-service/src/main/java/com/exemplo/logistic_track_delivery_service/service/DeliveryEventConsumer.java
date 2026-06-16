package com.exemplo.logistictrack.deliveryservice.service;

import com.exemplo.logistictrack.deliveryservice.entity.Delivery;
import com.exemplo.logistictrack.deliveryservice.repository.DeliveryRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class DeliveryEventConsumer {

    private final DeliveryRepository deliveryRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "order-created", groupId = "delivery-group")
    public void consumirPedidoCriado(String mensagem) {
        try {
            // Transforma o JSON recebido do Kafka em um Map para leitura rápida
            Map<?, ?> dados = objectMapper.readValue(mensagem, Map.class);
            Long orderId = Long.valueOf(dados.get("orderId").toString());

            // Cria uma nova entrega pendente no banco de dados
            Delivery delivery = Delivery.builder()
                    .orderId(orderId)
                    .status("CRIADO")
                    .build();

            deliveryRepository.save(delivery);
            System.out.println("Entrega registrada para o Pedido ID: " + orderId);
        } catch (Exception e) {
            System.err.println("Erro ao processar evento de pedido: " + e.getMessage());
        }
    }
}