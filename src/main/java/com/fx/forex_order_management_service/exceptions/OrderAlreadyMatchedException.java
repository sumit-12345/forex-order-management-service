package com.fx.forex_order_management_service.exceptions;

public class OrderAlreadyMatchedException extends OmsException {

    public OrderAlreadyMatchedException() {
        super("ORDER_ALREADY_MATCHED", 
              "Order is already matched. Cannot modify or cancel.");
    }
}
