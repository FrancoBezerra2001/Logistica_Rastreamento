package com.exemplo.logistic_track_auth_service.controller;

import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class AuthController { 
    private final AuthService authService;

    @PostMapping
    @PreAuthorize("hasRole('CLIENTE')") // Garante que apenas CLIENTES criem pedidos
    public ResponseEntity<OrderResponseDTO> createOrder(@RequestBody OrderRequestDTO dto, Principal principal) {
        // O clienteId é extraído do token JWT autenticado via Security Context
        String clienteId = principal.getName(); 
        OrderResponseDTO response = orderService.criarPedido(dto, clienteId);
        return new ResponseEntity?(response, HttpStatus.CREATED);
    }
    
}
