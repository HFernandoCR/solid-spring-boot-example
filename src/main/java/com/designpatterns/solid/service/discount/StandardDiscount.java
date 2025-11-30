package com.designpatterns.solid.service.discount;

import org.springframework.stereotype.Component;

@Component
public class StandardDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount * 0.05; // 5% de descuento base
    }
}