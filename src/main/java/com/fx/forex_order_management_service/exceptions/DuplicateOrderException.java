package com.fx.forex_order_management_service.exceptions;

public class DuplicateOrderException extends OmsException {

    public DuplicateOrderException() {
        super("DUPLICATE_ORDER", "Duplicate order submission detected.");
    }
}
