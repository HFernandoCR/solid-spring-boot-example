package com.designpatterns.solid.service.notification;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary // Se usará por defecto si no se especifica otro
public class EmailNotification implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.println("EMAIL: Enviando correo a " + recipient + ": " + message);
    }
}