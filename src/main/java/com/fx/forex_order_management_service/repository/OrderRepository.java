package com.fx.forex_order_management_service.repository;

import com.fx.forex_order_management_service.constants.OrderStatus;
import com.fx.forex_order_management_service.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatus(OrderStatus status);

    List<Order> findByClientId(Long clientId);

    List<Order> findByBaseCurrencyAndQuoteCurrency(String base, String quote);

    boolean existsByClientIdAndCreatedAtBetween(Long clientId,
                                                java.time.LocalDateTime start,
                                                java.time.LocalDateTime end);
}
