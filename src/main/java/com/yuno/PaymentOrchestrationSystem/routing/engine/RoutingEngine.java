package com.yuno.PaymentOrchestrationSystem.routing.engine;

import org.springframework.stereotype.Component;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentType;
import com.yuno.PaymentOrchestrationSystem.enums.ProviderType;
import com.yuno.PaymentOrchestrationSystem.exception.ResourceNotFoundException;
import com.yuno.PaymentOrchestrationSystem.payment.entity.PaymentEntity;
import com.yuno.PaymentOrchestrationSystem.routing.strategy.RoutingStrategy;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class RoutingEngine {

    private final Map<PaymentType, RoutingStrategy> routingStrategyMap;

    public RoutingEngine(List<RoutingStrategy> strategies) {
        this.routingStrategyMap = new EnumMap<>(PaymentType.class);
        for (RoutingStrategy strategy : strategies) {
            routingStrategyMap.put(strategy.getSupportedPaymentType(), strategy);
        }
    }

    public ProviderType determineProvider(PaymentEntity payment) {
        RoutingStrategy strategy = routingStrategyMap.get(payment.getPaymentType());

        if (strategy == null) {
            throw new ResourceNotFoundException(
                    "No routing strategy found for payment type: " + payment.getPaymentType()
            );
        }

        return strategy.route(payment);
    }
}