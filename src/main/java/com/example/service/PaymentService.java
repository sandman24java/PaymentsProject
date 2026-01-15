package com.example.service;

import com.example.dto.PaymentDTO;
import com.example.entity.PaymentEntity;

import java.util.List;
import java.util.Optional;

public interface PaymentService {

    void makePayment(PaymentDTO paymentDTO);

    List<PaymentDTO> getPayments();

    List<PaymentDTO> getPaymentsByUserId(Integer userId);

    PaymentDTO getPaymentByPaymentId(Integer paymentId);


}
