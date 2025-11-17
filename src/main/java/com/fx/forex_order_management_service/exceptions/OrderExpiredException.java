package com.fx.forex_order_management_service.exceptions;

public class OrderExpiredException extends OmsException {

    public OrderExpiredException() {
        super("ORDER_EXPIRED", "Order has already expired.");
    }
}
