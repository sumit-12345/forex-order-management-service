package com.fx.forex_order_management_service.repository;

import com.fx.forex_order_management_service.entity.OrderLimit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OrderLimitRepository extends JpaRepository<OrderLimit, Long> {

    OrderLimit findByClientIdAndCurrencyPairId(Long clientId, Long currencyPairId);
}
