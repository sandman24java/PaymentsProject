package com.example.service;

import com.example.dto.PaymentDTO;
import com.example.entity.PaymentEntity;
import com.example.entity.UserEntity;
import com.example.exceptions.PaymentErrorEnum;
import com.example.exceptions.PaymentException;
import com.example.repository.PaymentRepo;
import com.example.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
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
    public void makePayment(PaymentDTO paymentDTO){
        Long idFromPayment = this.initialisePayment(paymentDTO.userId(),paymentDTO.amount());
        this.updateBalance(paymentDTO.userId(),paymentDTO.amount());
        this.finalisePayment(idFromPayment);
    }

    @Transactional
    @Override
    public Long initialisePayment(Long userId, BigDecimal amount) {
        UserEntity user = userRepo.findById(userId)
                .orElseThrow(() -> new PaymentException(PaymentErrorEnum.NO_SUCH_USER));
        PaymentEntity payment = new PaymentEntity();
        payment.setStatus("PENDING");
        payment.setCreatedAt(LocalDateTime.now());
        payment.setAmount(amount);
        payment.setUser(user);
        PaymentEntity saved = paymentRepo.save(payment);
        return saved.getPaymentId();
    }

    @Transactional
    @Override
    public void updateBalance(Long userId, BigDecimal amount){
        UserEntity user = userRepo.findById(userId)
                .orElseThrow(() -> new PaymentException(PaymentErrorEnum.NO_SUCH_USER));
        if(user.getBalance().compareTo(amount) < 0) {
            throw new PaymentException(PaymentErrorEnum.INSUFFICIENT_BALANCE);
        }
        user.setBalance(user.getBalance().subtract(amount));
    }

    @Transactional
    @Override
    public void finalisePayment(Long paymentId) {
        PaymentEntity payment = paymentRepo.findById(paymentId).orElseThrow(()->new PaymentException(PaymentErrorEnum.NO_SUCH_PAYMENT));
        payment.setStatus("SUCCESS");
    }

    @Override
    public List<PaymentDTO> getPayments() {
        return paymentRepo.findAll().stream().map(
                p -> new PaymentDTO(
                        p.getUser().getId(),
                        p.getPaymentId(),
                        p.getAmount(),
                        p.getStatus(),
                        p.getCreatedAt())
        ).toList();
    }

    @Override
    public List<PaymentDTO> getPaymentsByUserId(Long userId) {
        userRepo.findById(userId).orElseThrow(()->new PaymentException(PaymentErrorEnum.NO_SUCH_USER));
        List<PaymentEntity> paymentsList = paymentRepo.findPaymentsByUserId(userId);
        return  paymentsList.stream().map(p->new PaymentDTO(
                p.getPaymentId(),
                p.getAmount(),
                p.getStatus(),
                p.getCreatedAt())
                ).toList();
    }

    @Override
    public PaymentDTO getPaymentByPaymentId(Long paymentId) {
        PaymentEntity paymentEntity = paymentRepo.findById(paymentId).orElseThrow(() -> new PaymentException(PaymentErrorEnum.NO_SUCH_PAYMENT));
        return  new PaymentDTO(paymentEntity.getPaymentId(),paymentEntity.getAmount(),paymentEntity.getStatus(),paymentEntity.getCreatedAt());
    }
}
