package com.islandstudio.apcare.constant;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum PaymentStatus {
    PENDING,
    PAID,
    PENDING_BY_INSURANCE,
    PAID_BY_INSURANCE,;

    @Override
    public String toString() {
        return Arrays.stream(this.name()
                        .toLowerCase()
                        .split("_"))
                .map(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1))
                .collect(Collectors.joining(" "));
    }

    public static PaymentStatus fromString(String paymentStatus) {
        if (paymentStatus == null || paymentStatus.isEmpty()) {
            return null;
        }

        try {
            return PaymentStatus.valueOf(paymentStatus.toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
