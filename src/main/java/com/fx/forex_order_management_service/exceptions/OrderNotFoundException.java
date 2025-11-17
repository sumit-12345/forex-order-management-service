// src/main/java/com/example/oms/exception/OrderNotFoundException.java
package com.fx.forex_order_management_service.exceptions;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String message) {
        super(message);
    }
}
