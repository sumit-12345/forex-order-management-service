package com.fx.forex_order_management_service.service;


import com.fx.forex_order_management_service.dto.CreateOrderRequest;
import com.fx.forex_order_management_service.entity.Order;

public interface OrderService {
    Order createOrder(CreateOrderRequest request);
    Order getOrderById(Long id);
}