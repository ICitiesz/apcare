package com.islandstudio.apcare.result;

import com.islandstudio.apcare.entity.domain.Payment;

public interface PaymentResult {
    sealed interface CreatePaymentResult {
        record Success(Payment payment) implements CreatePaymentResult {}
        record PaymentAlreadyExist(String message) implements CreatePaymentResult {}
        record Error(String message) implements CreatePaymentResult {}
    }
}
