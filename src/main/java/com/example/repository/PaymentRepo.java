package com.example.repository;

import com.example.entity.PaymentEntity;

import java.util.List;
import java.util.Optional;

public interface PaymentRepo {

    int initializePayment(Integer userId, Integer amount);

    void finalizePayment(Integer paymentId);

    List<PaymentEntity> getPayments();

    List<PaymentEntity> getPaymentsByUserId(Integer userId);

    Optional<PaymentEntity> getPaymentByPaymentId(Integer paymentId);

}
