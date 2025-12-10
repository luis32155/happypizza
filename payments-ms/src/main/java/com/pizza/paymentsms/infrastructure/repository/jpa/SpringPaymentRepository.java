package com.pizza.paymentsms.infrastructure.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringPaymentRepository extends JpaRepository<PaymentEntity, Long> {
}
