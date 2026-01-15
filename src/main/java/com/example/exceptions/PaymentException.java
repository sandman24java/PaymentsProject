package com.example.exceptions;

import com.example.exceptions.base.BaseErrorService;
import com.example.exceptions.base.BaseException;
import lombok.Getter;



@Getter
public class PaymentException extends BaseException {

    private static final long serialVersionUID = 1L;

    public PaymentException(BaseErrorService baseErrorService, Throwable throwable, Object... args) {
        super((BaseErrorService) baseErrorService, throwable, args);
    }

    public PaymentException(BaseErrorService baseErrorService, Object... args) {
        super((BaseErrorService) baseErrorService, args);
    }
}
