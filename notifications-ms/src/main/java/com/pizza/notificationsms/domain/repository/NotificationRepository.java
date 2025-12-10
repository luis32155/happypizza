package com.pizza.notificationsms.domain.repository;

import com.pizza.notificationsms.domain.model.Notification;

public interface NotificationRepository {
    Notification save(Notification notification);
}
