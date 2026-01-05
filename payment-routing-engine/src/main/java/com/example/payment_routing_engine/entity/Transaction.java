package com.example.payment_routing_engine.entity;

import com.example.payment_routing_engine.enums.PaymentMethod;
import com.example.payment_routing_engine.enums.PaymentStatus;

public class Transaction {

    private Double amount;
    private PaymentMethod method;
    private PaymentStatus status;
    private String failureReason;

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }
}
