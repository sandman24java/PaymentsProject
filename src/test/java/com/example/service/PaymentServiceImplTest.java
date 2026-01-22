package com.example.service;

import com.example.dto.PaymentDTO;
import com.example.entity.PaymentEntity;
import com.example.exceptions.PaymentException;
import com.example.repository.PaymentRepo;
import com.example.repository.UserRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

//@ExtendWith(MockitoExtension.class)
//public class PaymentServiceImplTest {
//    PaymentDTO TESTABLE_DTO_4_PARAMS;
//    PaymentDTO TESTABLE_DTO_5_PARAMS;
//    PaymentEntity TESTABLE_ENTITY;
//
//    @BeforeEach
//    void setUp() {
//        TESTABLE_DTO_4_PARAMS = new PaymentDTO(1, 1, "test1", "test2");
//        TESTABLE_DTO_5_PARAMS = new PaymentDTO(1, 1, 1, "test1", "test2");
//        TESTABLE_ENTITY = new PaymentEntity(1,1,1,"test1","test2");
//    }
//
//    @Mock
//    private UserRepo userRepo;
//    @Mock
//    private PaymentRepo paymentRepo;
//    @InjectMocks
//    private PaymentServiceImpl paymentServiceImpl;
//
//
//
//    @Test
//    void getPaymentsTest(){
//        Mockito.when(paymentRepo.getPayments())
//                .thenReturn(List.of(TESTABLE_ENTITY));
//        List<PaymentDTO> actualList = paymentServiceImpl.getPayments();
//        List<PaymentDTO> expectedList = List.of(TESTABLE_DTO_5_PARAMS);
//        Assertions.assertEquals(actualList,expectedList);
//    }
//
//    @Test
//    void getPaymentsByUserIdTest(){
//        Mockito.when(paymentRepo
//                .getPaymentsByUserId(1))
//                .thenReturn(
//                        List.of(
//                                TESTABLE_ENTITY));
//        List<PaymentDTO> actualList = paymentServiceImpl.getPaymentsByUserId(1);
//        List<PaymentDTO> expectedList = List.of(TESTABLE_DTO_4_PARAMS);
//        Assertions.assertEquals(actualList,expectedList);
//    }
//
//    @Test
//    void getPaymentByPaymentIdTestSuccess(){
//        Mockito.when(paymentRepo.getPaymentByPaymentId(Mockito.anyInt())).thenReturn(Optional.of(TESTABLE_ENTITY));
//        PaymentDTO actualList = paymentServiceImpl.getPaymentByPaymentId(Mockito.anyInt());
//        PaymentDTO expectedList = TESTABLE_DTO_5_PARAMS;
//        Assertions.assertEquals(actualList,expectedList);
//    }
//
//    @Test
//    void getPaymentByPaymentIdTestFail(){
//        Mockito.when(paymentRepo.getPaymentByPaymentId(Mockito.anyInt())).thenReturn(Optional.empty());
//        Assertions.assertThrows(PaymentException.class,()->paymentServiceImpl.getPaymentByPaymentId(Mockito.anyInt()));
//    }
//
//    @Test
//    void makePaymentTest() {
//
//        int userId = 1;
//        int amount = 500;
//        int expectedPaymentId = 777;
//        PaymentDTO dto = new PaymentDTO(null, userId, amount, "NEW", "2026-01-16");
//
//        Mockito.when(paymentRepo.initializePayment(userId, amount))
//                .thenReturn(expectedPaymentId);
//
//        paymentServiceImpl.makePayment(dto);
//
//        Mockito.verify(paymentRepo).initializePayment(userId, amount);
//
//        Mockito.verify(userRepo).updateBalance(userId, amount);
//
//        Mockito.verify(paymentRepo).finalizePayment(expectedPaymentId);
//    }
//}
