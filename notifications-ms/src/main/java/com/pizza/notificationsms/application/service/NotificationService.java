package com.pizza.notificationsms.application.service;

import com.pizza.notificationsms.domain.model.Notification;
import com.pizza.notificationsms.domain.repository.NotificationRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository repository;

    public Mono<Notification> send(Notification notification) {
        return Mono.fromCallable(() -> {
            notification.setStatus("SENT");
            notification.setCreatedAt(LocalDateTime.now());
            return repository.save(notification);
        }).subscribeOn(Schedulers.boundedElastic());
    }
}
