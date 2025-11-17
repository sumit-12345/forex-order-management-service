package com.fx.forex_order_management_service.exceptions;

public class OrderCannotBeCancelledException extends OmsException {

    public OrderCannotBeCancelledException(String id) {
        super("CANNOT_CANCEL_ORDER", 
              "Order cannot be cancelled: " + id);
    }
}
