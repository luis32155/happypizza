package com.pizza.notificationsms.expose.web;

import lombok.Data;

@Data
public class NotificationRequest {
    private String destination;
    private String message;
    private String channel;
}
