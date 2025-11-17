package com.fx.forex_order_management_service.repository;

import com.fx.forex_order_management_service.constants.ClientStatus;
import com.fx.forex_order_management_service.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    boolean existsByEmail(String email);

    Optional<Client> findByEmail(String email);
    Optional<Client> findByName(String name);
    Client findByIdAndStatus(Long id, ClientStatus status);
}
