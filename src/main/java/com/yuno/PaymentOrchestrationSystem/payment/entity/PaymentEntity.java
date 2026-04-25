package com.yuno.PaymentOrchestrationSystem.payment.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentStatus;
import com.yuno.PaymentOrchestrationSystem.enums.PaymentType;
import com.yuno.PaymentOrchestrationSystem.enums.ProviderType;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, updatable = false)
    private String paymentReference;

    @Column(nullable = false)
    private String merchantId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, length = 10)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentType paymentType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;

    // ⭐ Which provider was used
    @Enumerated(EnumType.STRING)
    private ProviderType provider;

    // ⭐ Retry tracking
    @Column(nullable = false)
    private int retryCount;

    // ⭐ Idempotency support
    @Column(unique = true)
    private String idempotencyKey;

    // Audit fields
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;
}