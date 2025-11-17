package com.fx.forex_order_management_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class ForexOrderManagementServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(ForexOrderManagementServiceApplication.class, args);
	}

}
