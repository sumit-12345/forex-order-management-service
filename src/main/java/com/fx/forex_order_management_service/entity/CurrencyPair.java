package com.fx.forex_order_management_service.entity;

import com.fx.forex_order_management_service.constants.CurrencyPairStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "currency_pairs")
public class CurrencyPair {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String baseCurrency;
    private String quoteCurrency;

    @Enumerated(EnumType.STRING)
    private CurrencyPairStatus status;
}
