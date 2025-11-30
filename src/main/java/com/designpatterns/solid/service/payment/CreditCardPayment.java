package com.designpatterns.solid.service.payment;

import org.springframework.stereotype.Service;

@Service("creditCard")
public class CreditCardPayment implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("PAGO: Procesando $" + amount + " con Tarjeta de Crédito.");
    }
}