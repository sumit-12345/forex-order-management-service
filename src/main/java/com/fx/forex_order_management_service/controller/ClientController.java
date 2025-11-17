package com.fx.forex_order_management_service.controller;

import com.fx.forex_order_management_service.dto.ClientRequest;
import com.fx.forex_order_management_service.entity.Client;
import com.fx.forex_order_management_service.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping
    public ResponseEntity<Client> registerClient(@Valid @RequestBody ClientRequest client) {
        Client savedClient = clientService.registerClient(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedClient);
    }

    @GetMapping
    public List<Client> getClients() {
        return clientService.getAllClients();
    }
}