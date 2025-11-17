package com.fx.forex_order_management_service.exceptions;

public class InvalidCurrencyPairException extends OmsException {

    public InvalidCurrencyPairException(String base, String quote) {
        super("INVALID_CURRENCY_PAIR",
                "Invalid currency pair: " + base + "/" + quote);
    }
}
