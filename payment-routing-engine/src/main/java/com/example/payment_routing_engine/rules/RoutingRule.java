package com.example.payment_routing_engine.rules;

import com.example.payment_routing_engine.enums.PaymentMethod;

public interface RoutingRule {
    PaymentMethod selectMethod(int failureCount);
}
