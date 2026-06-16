package com.exemplo.logistictrack.orderservice.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuthEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendOrderCreatedEvent(Long orderId, String clienteId) {
        // Envia uma mensagem simples JSON ou String (Pode evoluir para um DTO de evento)
        String payload = String.format("{\"orderId\": %d, \"clienteId\": \"%s\", \"status\": \"CRIADO\"}", orderId, clienteId);
        kafkaTemplate.send("order-created", orderId.toString(), payload);
    }
}