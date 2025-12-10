package com.pizza.paymentsms.application.service;

import com.pizza.paymentsms.domain.model.Payment;
import com.pizza.paymentsms.domain.repository.PaymentRepository;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public Mono<Payment> processPayment(Payment payment) {
        return Mono.fromCallable(() -> {
            payment.setStatus("APPROVED");
            payment.setTransactionId(UUID.randomUUID().toString());
            payment.setCreatedAt(LocalDateTime.now());
            return paymentRepository.save(payment);
        }).subscribeOn(Schedulers.boundedElastic());
    }
}
