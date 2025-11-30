package com.designpatterns.solid.controller;

import com.designpatterns.solid.model.Order;
import com.designpatterns.solid.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class OrderController implements CommandLineRunner {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public void run(String... args) {
        // Simulación de una petición entrante
        Order newOrder = new Order("ORD-2024", 200.00, "cliente@empresa.com");
        orderService.processOrder(newOrder);
    }
}