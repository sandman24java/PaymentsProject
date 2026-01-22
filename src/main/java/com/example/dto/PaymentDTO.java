package com.example.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentDTO(Long paymentId, Long userId, BigDecimal amount, String status, LocalDateTime createdAt) {
    public PaymentDTO(Long paymentId, BigDecimal amount, String status, LocalDateTime createdAt){
        this(paymentId,0L,amount,status,createdAt);
    }
    public PaymentDTO(Long userId,BigDecimal amount) {
        this(0L, userId, amount, "UNKNOWN", null);
    }
}
