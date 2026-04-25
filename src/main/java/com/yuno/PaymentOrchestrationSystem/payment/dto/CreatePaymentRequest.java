package com.yuno.PaymentOrchestrationSystem.payment.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentType;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatePaymentRequest {

    @NotBlank(message = "merchantId is required")
    private String merchantId;

    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.01", message = "amount must be greater than 0")
    private BigDecimal amount;

    @NotBlank(message = "currency is required")
    private String currency;

    @NotNull(message = "paymentType is required")
    private PaymentType paymentType;

    // ⭐ CRITICAL for idempotency
    @NotBlank(message = "idempotencyKey is required")
    private String idempotencyKey;
}