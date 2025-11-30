package com.designpatterns.solid.repository;

import com.designpatterns.solid.model.Order;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public void save(Order order) {
        System.out.println("BD: Guardando pedido " + order.getId() + " en la base de datos.");
    }
}