package com.exemplo.logistictrack.authservice.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class AuthRequestDTO {
    private String username;
    private String password;
}