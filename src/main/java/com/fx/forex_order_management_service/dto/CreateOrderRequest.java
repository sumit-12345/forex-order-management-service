// src/main/java/com/example/oms/dto/CreateOrderRequest.java
package com.fx.forex_order_management_service.dto;

import com.fx.forex_order_management_service.constants.OrderType;
import com.fx.forex_order_management_service.constants.Side;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class CreateOrderRequest {

    @NotBlank(message = "Client ID is mandatory")
    private String clientId;

    @NotBlank(message = "Base currency is mandatory")
    private String baseCurrency;

    @NotBlank(message = "Quote currency is mandatory")
    private String quoteCurrency;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    private BigDecimal amount;

    @NotNull(message = "Rate is required")
    @DecimalMin(value = "0.0001", message = "Rate must be positive")
    private BigDecimal rate;

    @NotNull(message = "Order type is required")
    private OrderType orderType;

    @NotNull(message = "Side is required")
    private Side side;

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getBaseCurrency() {
        return baseCurrency;
    }

    public void setBaseCurrency(String baseCurrency) {
        this.baseCurrency = baseCurrency;
    }

    public String getQuoteCurrency() {
        return quoteCurrency;
    }

    public void setQuoteCurrency(String quoteCurrency) {
        this.quoteCurrency = quoteCurrency;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    public Side getSide() {
        return side;
    }

    public void setSide(Side side) {
        this.side = side;
    }
}
