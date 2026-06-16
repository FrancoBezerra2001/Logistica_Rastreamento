package com.exemplo.logistictrack.trackingservice.dto;

import com.exemplo.logistictrack.orderservice.entity.OrderStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class OrderResponseDTO {
    private Long id;
    private String clienteId;
    private String enderecoEntrega;
    private OrderStatus status;
    private LocalDateTime dataCriacao;
}