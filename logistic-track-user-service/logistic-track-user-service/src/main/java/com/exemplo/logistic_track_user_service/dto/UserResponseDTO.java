package com.exemplo.logistictrack.userservice.dto;

import com.exemplo.logistictrack.orderservice.entity.OrderStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserResponseDTO {
    private Long id;
    private String clienteId;
    private String enderecoEntrega;
    private OrderStatus status;
    private LocalDateTime dataCriacao;
}