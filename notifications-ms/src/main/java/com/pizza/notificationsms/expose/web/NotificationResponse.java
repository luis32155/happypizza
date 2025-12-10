package com.pizza.notificationsms.expose.web;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NotificationResponse {
    private Long id;
    private String destination;
    private String message;
    private String channel;
    private String status;
    private LocalDateTime createdAt;
}
