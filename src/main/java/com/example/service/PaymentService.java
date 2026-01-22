package com.example.service;

import com.example.dto.PaymentDTO;
import java.math.BigDecimal;
import java.util.List;

public interface PaymentService {

    void makePayment(PaymentDTO paymentDTO);

    Long initialisePayment(Long userId, BigDecimal amount);

    void updateBalance(Long userId,BigDecimal amount);

    void finalisePayment(Long paymentId);

    List<PaymentDTO> getPayments();

    List<PaymentDTO> getPaymentsByUserId(Long userId);

    PaymentDTO getPaymentByPaymentId(Long paymentId);

}
