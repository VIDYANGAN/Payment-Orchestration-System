package com.yuno.PaymentOrchestrationSystem.provider.impl;

import org.springframework.stereotype.Component;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentStatus;
import com.yuno.PaymentOrchestrationSystem.enums.ProviderType;
import com.yuno.PaymentOrchestrationSystem.payment.dto.ProviderPaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.entity.PaymentEntity;
import com.yuno.PaymentOrchestrationSystem.provider.connector.PaymentProvider;

@Component
public class ProviderAConnector implements PaymentProvider {

    @Override
    public ProviderType getProviderType() {
        return ProviderType.PROVIDER_A;
    }

    @Override
    public ProviderPaymentResponse processPayment(PaymentEntity payment) {
        return ProviderPaymentResponse.builder()
                .success(true)
                .paymentStatus(PaymentStatus.SUCCESS)
                .providerType(ProviderType.PROVIDER_A)
                .providerReference("PA-" + payment.getPaymentReference())
                .message("Payment processed successfully by Provider A")
                .build();
    }
}