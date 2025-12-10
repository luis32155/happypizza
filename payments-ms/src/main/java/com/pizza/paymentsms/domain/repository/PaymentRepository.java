package com.pizza.paymentsms.domain.repository;

import com.pizza.paymentsms.domain.model.Payment;

public interface PaymentRepository {
    Payment save(Payment payment);
}
