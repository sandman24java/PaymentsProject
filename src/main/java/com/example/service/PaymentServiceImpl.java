package com.example.service;

import com.example.dto.PaymentDTO;
import com.example.entity.PaymentEntity;
import com.example.exceptions.PaymentErrorEnum;
import com.example.exceptions.PaymentException;
import com.example.repository.PaymentRepo;
import com.example.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class PaymentServiceImpl implements PaymentService{
    private final PaymentRepo paymentRepo;
    private final UserRepo userRepo;

    @Autowired
    public PaymentServiceImpl(PaymentRepo paymentRepo, UserRepo userRepo){
        this.paymentRepo = paymentRepo;
        this.userRepo = userRepo;
    }

    @Transactional
    @Override
    public void makePayment(PaymentDTO paymentDTO) {
        Integer paymentId = paymentRepo.initializePayment(paymentDTO.userId(),paymentDTO.amount());
        userRepo.updateBalance(paymentDTO.userId(),paymentDTO.amount());
        paymentRepo.finalizePayment(paymentId);
    }

    @Override
    public List<PaymentDTO> getPayments() {
        return paymentRepo.getPayments().stream().map(
                p -> new PaymentDTO(
                        p.getPaymentId(),
                        p.getUserId(),
                        p.getAmount(),
                        p.getStatus(),
                        p.getCreatedAt())
        ).toList();
    }

    @Override
    public List<PaymentDTO> getPaymentsByUserId(Integer userId) {
        List<PaymentEntity> paymentsList = paymentRepo.getPaymentsByUserId(userId);
        return  paymentsList.stream().map(p->new PaymentDTO(
                p.getPaymentId(),
                p.getAmount(),
                p.getStatus(),
                p.getCreatedAt())
                ).toList();
    }

    @Override
    public PaymentDTO getPaymentByPaymentId(Integer paymentId) {
        PaymentEntity paymentEntity = paymentRepo.getPaymentByPaymentId(paymentId).orElseThrow(() -> new PaymentException(PaymentErrorEnum.NO_SUCH_PAYMENT));
        return  new PaymentDTO(paymentEntity.getPaymentId(),paymentEntity.getUserId(),paymentEntity.getAmount(),paymentEntity.getStatus(),paymentEntity.getCreatedAt());
    }
}
