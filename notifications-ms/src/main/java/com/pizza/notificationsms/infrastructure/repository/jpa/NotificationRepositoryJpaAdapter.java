package com.pizza.notificationsms.infrastructure.repository.jpa;

import com.pizza.notificationsms.domain.model.Notification;
import com.pizza.notificationsms.domain.repository.NotificationRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationRepositoryJpaAdapter implements NotificationRepository {

    private final SpringNotificationRepository repository;

    @Override
    public Notification save(Notification notification) {
        NotificationEntity entity = toEntity(notification);
        if (entity.getCreatedAt() == null) {
            entity.setCreatedAt(LocalDateTime.now());
        }
        return toDomain(repository.save(entity));
    }

    private NotificationEntity toEntity(Notification notification) {
        return NotificationEntity.builder()
                .id(notification.getId())
                .destination(notification.getDestination())
                .message(notification.getMessage())
                .channel(notification.getChannel())
                .status(notification.getStatus())
                .createdAt(notification.getCreatedAt())
                .build();
    }

    private Notification toDomain(NotificationEntity entity) {
        return Notification.builder()
                .id(entity.getId())
                .destination(entity.getDestination())
                .message(entity.getMessage())
                .channel(entity.getChannel())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
