package com.exemplo.logistictrack.trackingservice.controller;

import com.exemplo.logistictrack.orderservice.dto.OrderRequestDTO;
import com.exemplo.logistictrack.orderservice.dto.OrderResponseDTO;
import com.exemplo.logistictrack.orderservice.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.security.Principal;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasRole('CLIENTE')") // Garante que apenas CLIENTES criem pedidos
    public ResponseEntity<OrderResponseDTO> createOrder(@RequestBody OrderRequestDTO dto, Principal principal) {
        // O clienteId é extraído do token JWT autenticado via Security Context
        String clienteId = principal.getName(); 
        OrderResponseDTO response = orderService.criarPedido(dto, clienteId);
        return new ResponseEntity?(response, HttpStatus.CREATED);
    }
}
