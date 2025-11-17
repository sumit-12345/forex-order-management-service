package com.fx.forex_order_management_service.exceptions;

public class BusinessRuleViolationException extends OmsException {

    public BusinessRuleViolationException(String message) {
        super("BUSINESS_RULE_VIOLATION", message);
    }
}
