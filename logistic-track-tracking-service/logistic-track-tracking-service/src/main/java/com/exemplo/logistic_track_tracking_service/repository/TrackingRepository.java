package com.exemplo.logistictrack.trackingservice.repository;

import com.exemplo.logistictrack.trackingservice.entity.TrackingHistory;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface TrackingRepository extends MongoRepository<TrackingHistory, String> {
    Optional<TrackingHistory> findByOrderId(Long orderId);
}
