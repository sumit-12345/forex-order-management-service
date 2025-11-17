package com.fx.forex_order_management_service.service.impl;

import ch.qos.logback.core.encoder.JsonEscapeUtil;
import com.fx.forex_order_management_service.constants.OrderStatus;
import com.fx.forex_order_management_service.dto.CreateOrderRequest;
import com.fx.forex_order_management_service.entity.Client;
import com.fx.forex_order_management_service.entity.Order;
import com.fx.forex_order_management_service.exceptions.OrderNotFoundException;
import com.fx.forex_order_management_service.repository.ClientRepository;
import com.fx.forex_order_management_service.repository.OrderRepository;
import com.fx.forex_order_management_service.service.KafkaProducer;
import com.fx.forex_order_management_service.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private KafkaProducer producer;

    private static final String ORDER_CREATED_TOPIC = "orders.created";

    @Override
    @Transactional
    public Order createOrder(CreateOrderRequest request) {

        // Field validation (basic additional checks if needed)
        if(request.getBaseCurrency().equalsIgnoreCase(request.getQuoteCurrency())) {
            throw new IllegalArgumentException("Base and quote currency cannot be the same");
        }
        Optional<Client> clientById = clientRepository.findById(Long.parseLong(request.getClientId()));
        // Create order entity
        Order order = new Order();
        order.setClient(clientById.get());
        order.setBaseCurrency(request.getBaseCurrency().toUpperCase());
        order.setQuoteCurrency(request.getQuoteCurrency().toUpperCase());
        order.setAmount(request.getAmount());
        order.setRate(request.getRate());
        order.setSide(request.getSide());
        order.setOrderType(request.getOrderType());
        order.setStatus(OrderStatus.NEW);
        order.setCreatedAt(LocalDateTime.now());

        // Persist to DB
        Order savedOrder = orderRepository.save(order);

        // Publish event to Kafka
        String jsonOrder = "{\"id\":" + savedOrder.getId() +
                ",\"clientId\":\"" + savedOrder.getClient().getId() + "\"" +
                ",\"baseCurrency\":\"" + savedOrder.getBaseCurrency() + "\"" +
                ",\"quoteCurrency\":\"" + savedOrder.getQuoteCurrency() + "\"" +
                ",\"amount\":" + savedOrder.getAmount() +
                ",\"rate\":" + savedOrder.getRate() +
                ",\"orderType\":\"" + savedOrder.getOrderType() + "\"" +
                ",\"side\":\"" + savedOrder.getSide() + "\"" +
                ",\"status\":\"" + savedOrder.getStatus() + "\"" +
                ",\"createdAt\":\"" + savedOrder.getCreatedAt() + "\"}";
        producer.sendMessage(ORDER_CREATED_TOPIC,jsonOrder);
        return savedOrder;
    }

    @Override
    @Transactional(readOnly = true)
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + id));
    }
}