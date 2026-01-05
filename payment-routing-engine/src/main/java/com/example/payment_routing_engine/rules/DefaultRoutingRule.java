package com.example.payment_routing_engine.rules;

import com.example.payment_routing_engine.enums.PaymentMethod;

public class DefaultRoutingRule implements RoutingRule {

    @Override
    public PaymentMethod selectMethod(int failureCount) {
        if (failureCount == 0) {
            return PaymentMethod.UPI;
        }
        if (failureCount == 1) {
            return PaymentMethod.WALLET;
        }
        return PaymentMethod.CARD;
    }
}
