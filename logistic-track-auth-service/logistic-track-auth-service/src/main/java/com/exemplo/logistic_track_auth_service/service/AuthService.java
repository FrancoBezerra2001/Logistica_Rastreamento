package com.exemplo.logistictrack.authservice.service;

import com.exemplo.logistictrack.authservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UserRepository userRepository;

    public String autenticar(String email, String senha) {
        return userRepository.findByEmail(email)
                .filter(user -> user.getSenha().equals(senha)) // Em produção, use BCrypt
                .map(user -> "TOKEN_JWT_SIMULADO_ROLE_" + user.getRole() + "_USER_" + user.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciais inválidas"));
    }
}