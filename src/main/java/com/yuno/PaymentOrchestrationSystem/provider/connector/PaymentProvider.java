package com.yuno.PaymentOrchestrationSystem.provider.connector;

import com.yuno.PaymentOrchestrationSystem.enums.ProviderType;
import com.yuno.PaymentOrchestrationSystem.payment.dto.ProviderPaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.entity.PaymentEntity;

public interface PaymentProvider {

    ProviderType getProviderType();

    ProviderPaymentResponse processPayment(PaymentEntity payment);
}