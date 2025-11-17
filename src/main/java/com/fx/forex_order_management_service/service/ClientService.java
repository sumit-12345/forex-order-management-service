package com.fx.forex_order_management_service.service;

import com.fx.forex_order_management_service.constants.ClientStatus;
import com.fx.forex_order_management_service.dto.ClientRequest;
import com.fx.forex_order_management_service.entity.Client;
import com.fx.forex_order_management_service.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ClientService {

    private ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client registerClient(ClientRequest client) {
        // Optional: check for duplicate email
        clientRepository.findByEmail(client.getEmail())
                .ifPresent(c -> {
                    throw new IllegalArgumentException("Client with email already exists");
                });
        Client newClient = new Client();
        newClient.setName(client.getName());
        newClient.setEmail(client.getEmail());
        newClient.setStatus(ClientStatus.ACTIVE);
        newClient.setDailyLimit(BigDecimal.valueOf(4));
        newClient.setOrders(new ArrayList<>());
        return clientRepository.save(newClient);
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }
}
