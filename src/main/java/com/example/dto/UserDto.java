package com.example.dto;

import java.math.BigDecimal;
import java.util.List;

public record UserDto(
        Long id,
        String fullName,
        BigDecimal balance,
        List<PaymentDTO> payments
) {}
