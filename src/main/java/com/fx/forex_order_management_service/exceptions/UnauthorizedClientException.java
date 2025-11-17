package com.fx.forex_order_management_service.exceptions;

public class UnauthorizedClientException extends OmsException {

    public UnauthorizedClientException(String clientId) {
        super("CLIENT_NOT_ALLOWED",
              "Client is not allowed to trade: " + clientId);
    }
}
