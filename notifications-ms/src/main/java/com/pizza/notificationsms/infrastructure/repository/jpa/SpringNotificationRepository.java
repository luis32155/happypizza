package com.pizza.notificationsms.infrastructure.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringNotificationRepository extends JpaRepository<NotificationEntity, Long> {
}
