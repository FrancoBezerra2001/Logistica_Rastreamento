package com.exemplo.logistictrack.authservice.repository;

import com.exemplo.logistictrack.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AuthRepository extends JpaRepository<Order, Long> {
    List<Order> findByClienteId(String clienteId);
}