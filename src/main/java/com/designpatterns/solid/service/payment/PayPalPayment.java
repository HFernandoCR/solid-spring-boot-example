package com.designpatterns.solid.service.payment;

import org.springframework.stereotype.Service;

@Service("paypal")
public class PayPalPayment implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("PAGO: Procesando $" + amount + " con PayPal API.");
    }
}