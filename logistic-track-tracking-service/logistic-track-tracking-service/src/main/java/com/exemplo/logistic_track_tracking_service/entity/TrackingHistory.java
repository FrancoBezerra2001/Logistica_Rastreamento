package com.exemplo.logistictrack.trackingservice.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "tracking_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackingHistory {
    @Id
    private String id;
    private Long orderId;
    
    @Builder.Default
    private List<LogEvento> passos = new ArrayList<>();

    @Data
    @AllArgsConstructor
    public static class LogEvento {
        private String descricao;
        private LocalDateTime timestamp;
    }
}