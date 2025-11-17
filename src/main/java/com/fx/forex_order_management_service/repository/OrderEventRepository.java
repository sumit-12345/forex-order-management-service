package com.fx.forex_order_management_service.repository;

import com.fx.forex_order_management_service.constants.EventType;
import com.fx.forex_order_management_service.entity.OrderEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderEventRepository extends JpaRepository<OrderEvent, Long> {

    List<OrderEvent> findByOrderId(Long orderId);

    List<OrderEvent> findByEventType(EventType type);
}
