package com.designpatterns.solid.service.discount;

import org.springframework.stereotype.Component;

@Component
public class BlackFridayDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount * 0.20; // 20% de descuento adicional
    }
}