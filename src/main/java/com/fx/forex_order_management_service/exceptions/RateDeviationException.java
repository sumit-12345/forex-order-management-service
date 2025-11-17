package com.fx.forex_order_management_service.exceptions;

import java.math.BigDecimal;

public class RateDeviationException extends OmsException {

    public RateDeviationException(BigDecimal rate) {
        super("RATE_DEVIATION",
              "Rate deviation too high: " + rate);
    }
}
