package com.exemplo.logistictrack.deliveryservice.repository;

import com.exemplo.logistictrack.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    List<Delivery> findByClienteId(String clienteId);
}