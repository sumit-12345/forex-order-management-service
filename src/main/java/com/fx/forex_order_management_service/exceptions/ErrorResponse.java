package com.fx.forex_order_management_service.exceptions;

public record ErrorResponse(
        String errorCode,
        String message
) {}
