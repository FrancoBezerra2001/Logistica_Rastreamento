package com.exemplo.logistictrack.authservice.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Auth {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clienteId;
    private String enderecoEntrega;
    private BigDecimal valorFrete;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private LocalDateTime dataCriacao;
}