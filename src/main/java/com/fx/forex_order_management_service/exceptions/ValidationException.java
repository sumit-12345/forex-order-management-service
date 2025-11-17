package com.fx.forex_order_management_service.exceptions;

public class ValidationException extends OmsException {

    public ValidationException(String message) {
        super("VALIDATION_ERROR", message);
    }
}
