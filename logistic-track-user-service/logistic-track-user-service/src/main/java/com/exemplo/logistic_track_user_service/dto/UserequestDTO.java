package com.exemplo.logistictrack.userservice.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class UserRequestDTO {
    private String enderecoEntrega;
    private BigDecimal valorFrete;
}