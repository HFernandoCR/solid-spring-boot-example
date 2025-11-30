package com.designpatterns.solid.service.discount;

public interface DiscountStrategy {
    double applyDiscount(double totalAmount);
}