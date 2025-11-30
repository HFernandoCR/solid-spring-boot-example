package com.designpatterns.solid.service;

import com.designpatterns.solid.model.Order;
import com.designpatterns.solid.repository.OrderRepository;
import com.designpatterns.solid.service.discount.DiscountStrategy;
import com.designpatterns.solid.service.notification.NotificationService;
import com.designpatterns.solid.service.payment.PaymentProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final NotificationService notificationService;
    private final PaymentProcessor paymentProcessor;
    private final List<DiscountStrategy> discountStrategies;

    @Autowired
    public OrderService(OrderRepository orderRepository,
                        NotificationService notificationService,
                        @Qualifier("creditCard") PaymentProcessor paymentProcessor,
                        List<DiscountStrategy> discountStrategies) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
        this.paymentProcessor = paymentProcessor;
        this.discountStrategies = discountStrategies;
    }

    public void processOrder(Order order) {
        System.out.println("--- Iniciando Lógica de Negocio para Pedido " + order.getId() + " ---");

        // 1. Cálculo del total con descuentos (OCP)
        double finalAmount = order.getAmount();
        for (DiscountStrategy strategy : discountStrategies) {
            double discount = strategy.applyDiscount(order.getAmount());
            finalAmount -= discount;
            System.out.println("LOGICA: Aplicado descuento de $" + discount);
        }
        System.out.println("LOGICA: Total final a pagar: $" + finalAmount);

        // 2. Procesamiento de Pago (LSP / DIP)
        paymentProcessor.processPayment(finalAmount);

        // 3. Persistencia (SRP)
        orderRepository.save(order);

        // 4. Notificación (ISP / SRP)
        notificationService.send("Su pedido ha sido procesado exitosamente.", order.getCustomerContact());

        System.out.println("--- Fin del Proceso ---");
    }
}