package com.example.exceptions;


import com.example.exceptions.base.BaseErrorService;

public enum PaymentErrorEnum implements BaseErrorService {

    INSUFFICIENT_BALANCE("InsufficientBalanceException", "Insufficient balance", 404),

    NO_SUCH_PAYMENT("NoSuchPaymentException","No such payment found",404),

    NO_SUCH_USER("NoSuchUserException", "No such user found",404);


    final String message;

    final int httpStatus;

    final String errorCode;

    PaymentErrorEnum(String errorCode, String message, int httpStatus) {
        this.errorCode = errorCode;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public int getHttpStatus() {
        return httpStatus;
    }

    @Override
    public String getErrorCode() {
        return errorCode;
    }
}
