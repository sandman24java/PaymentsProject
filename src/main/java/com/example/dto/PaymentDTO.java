package com.example.dto;

public record PaymentDTO(Integer paymentId,Integer userId,Integer amount,String status,String createdAt) {
    public PaymentDTO(Integer paymentId,Integer amount,String status,String createdAt){
        this(paymentId,0,amount,status,createdAt);
    }
    public PaymentDTO(Integer userId,Integer amount) {
        this(0, userId, amount, "UNKNOWN", "unknown");
    }
}
