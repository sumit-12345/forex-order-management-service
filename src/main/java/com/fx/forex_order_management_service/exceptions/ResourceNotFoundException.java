package com.fx.forex_order_management_service.exceptions;

public class ResourceNotFoundException extends OmsException {

    public ResourceNotFoundException(String message) {
        super("NOT_FOUND", message);
    }
}
