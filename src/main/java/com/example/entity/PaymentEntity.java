package com.example.entity;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@EqualsAndHashCode
@Setter
@Getter
public class PaymentEntity {
    Integer paymentId;
    Integer userId;
    Integer amount;
    String status;
    String createdAt;

    public PaymentEntity(Integer paymentId,Integer userId,Integer amount,String status, String createdAt){
        this.paymentId = paymentId;
        this.userId = userId;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
    }

}
