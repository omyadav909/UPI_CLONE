package com.example.payment_routing_engine.service;

import com.example.payment_routing_engine.entity.Transaction;
import com.example.payment_routing_engine.enums.PaymentMethod;
import com.example.payment_routing_engine.enums.PaymentStatus;
import com.example.payment_routing_engine.rules.DefaultRoutingRule;
import org.springframework.stereotype.Service;

@Service
public class RoutingService {

    private final DefaultRoutingRule rule = new DefaultRoutingRule();

    public Transaction process(Double amount) {

        int failureCount = 0;

        while (failureCount < 3) {

            PaymentMethod method = rule.selectMethod(failureCount);
            boolean success = simulatePayment(method);

            if (success) {
                return buildTransaction(amount, method,
                        PaymentStatus.SUCCESS, null);
            }

            failureCount++;
        }

        return buildTransaction(amount, PaymentMethod.CARD,
                PaymentStatus.FAILED, "ALL_METHODS_FAILED");
    }

    private boolean simulatePayment(PaymentMethod method) {
        return Math.random() > 0.6;
    }

    private Transaction buildTransaction(
            Double amount,
            PaymentMethod method,
            PaymentStatus status,
            String reason) {

        Transaction tx = new Transaction();
        tx.setAmount(amount);
        tx.setMethod(method);
        tx.setStatus(status);
        tx.setFailureReason(reason);
        return tx;
    }
}
