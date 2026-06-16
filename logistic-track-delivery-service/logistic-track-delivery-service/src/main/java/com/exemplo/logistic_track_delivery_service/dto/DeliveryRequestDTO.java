package com.exemplo.logistictrack.deliveryservice.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderRequestDTO {
    private String enderecoEntrega;
    private BigDecimal valorFrete;
}