package com.yuno.PaymentOrchestrationSystem.routing.strategy;

import org.springframework.stereotype.Component;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentType;
import com.yuno.PaymentOrchestrationSystem.enums.ProviderType;
import com.yuno.PaymentOrchestrationSystem.payment.entity.PaymentEntity;

@Component
public class UpiRoutingStrategy implements RoutingStrategy {

    @Override
    public PaymentType getSupportedPaymentType() {
        return PaymentType.UPI;
    }

    @Override
    public ProviderType route(PaymentEntity payment) {
        return ProviderType.PROVIDER_B;
    }
}