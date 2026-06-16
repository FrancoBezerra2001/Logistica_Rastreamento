package com.exemplo.logistictrack.authservice.dto;

import com.exemplo.logistictrack.authservice.entity.OrderStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AuthResponseDTO {
    private Long id;
    private String clienteId;
    private String enderecoEntrega;
    private OrderStatus status;
    private LocalDateTime dataCriacao;
}