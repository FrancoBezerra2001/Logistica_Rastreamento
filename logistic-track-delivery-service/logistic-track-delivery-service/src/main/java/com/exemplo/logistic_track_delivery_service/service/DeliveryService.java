package com.exemplo.logistictrack.deliveryservice.service;

import com.exemplo.logistictrack.deliveryservice.entity.Delivery;
import com.exemplo.logistictrack.deliveryservice.repository.DeliveryRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Transactional
    public void atualizarStatus(Long deliveryId, String novoStatus, String entregadorId) {
        Delivery delivery = deliveryRepository.findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Entrega não encontrada"));

        // Regra de negócio: Entregador só mexe na dele
        if (delivery.getEntregadorId() != null && !delivery.getEntregadorId().equals(entregadorId)) {
            throw new RuntimeException("Esta entrega pertence a outro entregador");
        }

        // Se for a primeira atualização, vincula o entregador
        if (delivery.getEntregadorId() == null) {
            delivery.setEntregadorId(entregadorId);
            kafkaTemplate.send("delivery-assigned", deliveryId.toString(), "{\"deliveryId\":" + deliveryId + ",\"entregadorId\":\"" + entregadorId + "\"}");
        }

        delivery.setStatus(novoStatus);
        deliveryRepository.save(delivery);

        // Notifica o Tracking Service que o status mudou
        kafkaTemplate.send("delivery-updated", deliveryId.toString(), "{\"orderId\":" + delivery.getOrderId() + ",\"status\":\"" + novoStatus + "\"}");
    }
}