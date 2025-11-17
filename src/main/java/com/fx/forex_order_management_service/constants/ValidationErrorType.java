package com.fx.forex_order_management_service.constants;

public enum ValidationErrorType {
    INVALID_CURRENCY_PAIR,
    RATE_OUT_OF_RANGE,
    AMOUNT_OUT_OF_RANGE,
    CLIENT_LIMIT_EXCEEDED,
    DUPLICATE_ORDER,
    CUT_OFF_TIME_EXCEEDED,
    CLIENT_NOT_ALLOWED
}
