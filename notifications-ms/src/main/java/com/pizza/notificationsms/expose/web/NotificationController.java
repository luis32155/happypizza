package com.pizza.notificationsms.expose.web;

import com.pizza.notificationsms.application.service.NotificationService;
import com.pizza.notificationsms.domain.model.Notification;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public Mono<NotificationResponse> send(@RequestBody NotificationRequest request) {
        Notification notification = Notification.builder()
                .destination(request.getDestination())
                .message(request.getMessage())
                .channel(request.getChannel())
                .build();
        return notificationService.send(notification).map(this::toResponse);
    }

    private NotificationResponse toResponse(Notification notification) {
        return NotificationResponse.builder()
                .id(notification.getId())
                .destination(notification.getDestination())
                .message(notification.getMessage())
                .channel(notification.getChannel())
                .status(notification.getStatus())
                .createdAt(notification.getCreatedAt())
                .build();
    }
}
