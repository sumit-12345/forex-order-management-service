package com.fx.forex_order_management_service.exceptions;

import java.math.BigDecimal;

public class ClientLimitExceededException extends OmsException {

    public ClientLimitExceededException(BigDecimal amount) {
        super("CLIENT_LIMIT_EXCEEDED",
                "Client limit exceeded. Amount: " + amount);
    }
}
