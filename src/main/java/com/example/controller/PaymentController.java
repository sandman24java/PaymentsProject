package com.example.controller;


import com.example.dto.PaymentDTO;
import com.example.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping()
public class PaymentController {
    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    @PostMapping("/makepayment")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void makePayment(@RequestBody PaymentDTO paymentDTO){
        paymentService.makePayment(paymentDTO);
    }

    @GetMapping("/payments")
    @ResponseStatus(HttpStatus.OK)
    public List<PaymentDTO> getPayments() {
        return paymentService.getPayments();
    }

    @GetMapping("/user/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public List<PaymentDTO> getPaymentsByUserId(@PathVariable(name="userId") Integer id){
        return paymentService.getPaymentsByUserId(id);
    }

    @GetMapping("/payments/{paymentsId}")
    @ResponseStatus(HttpStatus.OK)
    public PaymentDTO getPaymentByPaymentId(@PathVariable(name="paymentsId") Integer id){
        return paymentService.getPaymentByPaymentId(id);
    }
}
