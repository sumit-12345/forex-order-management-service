package com.fx.forex_order_management_service.repository;

import com.fx.forex_order_management_service.constants.CurrencyPairStatus;
import com.fx.forex_order_management_service.entity.CurrencyPair;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CurrencyPairRepository extends JpaRepository<CurrencyPair, Long> {

    boolean existsByBaseCurrencyAndQuoteCurrencyAndStatus(
            String base,
            String quote,
            CurrencyPairStatus status
    );
}
