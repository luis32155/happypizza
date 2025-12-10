package com.pizza.notificationsms.domain.model;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    private Long id;
    private String destination;
    private String message;
    private String channel;
    private String status;
    private LocalDateTime createdAt;
}
