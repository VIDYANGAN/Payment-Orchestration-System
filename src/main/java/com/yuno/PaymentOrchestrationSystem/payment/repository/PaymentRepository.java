package com.yuno.PaymentOrchestrationSystem.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yuno.PaymentOrchestrationSystem.payment.entity.PaymentEntity;

import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<PaymentEntity, UUID> {

    //For idempotency check
    Optional<PaymentEntity> findByIdempotencyKey(String idempotencyKey);

    //For external reference lookup
    Optional<PaymentEntity> findByPaymentReference(String paymentReference);
}