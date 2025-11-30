# Sistema de Procesamiento de Pedidos (Ejemplo SOLID + Spring Boot)

Este proyecto es un ejemplo práctico e integral diseñado para la asignatura "Diseño e Implementación de Software con Patrones". Demuestra cómo aplicar los 5 principios SOLID y la separación de Lógica de Negocio en una aplicación moderna con Spring Boot.

## Descripción del Escenario

El sistema simula el procesamiento de una orden de compra que incluye:
1.  Aplicación dinámica de múltiples reglas de descuento.
2.  Procesamiento de pago a través de una pasarela (Tarjeta o PayPal).
3.  Persistencia de la orden.
4.  Notificación al cliente.

## Arquitectura y Patrones Aplicados

### 1. Principio de Responsabilidad Única (SRP)
Cada clase tiene una única razón para cambiar:
* `OrderRepository`: Exclusivo para acceso a datos.
* `NotificationService`: Exclusivo para comunicaciones.
* `PaymentProcessor`: Exclusivo para transacciones financieras.

### 2. Principio de Abierto/Cerrado (OCP)
El cálculo de descuentos es extensible sin modificación.
* Se inyecta una lista `List<DiscountStrategy>`.
* Para añadir un nuevo descuento, simplemente se crea una nueva clase con la anotación `@Component` que implemente `DiscountStrategy`. No se toca el servicio principal.

### 3. Principio de Sustitución de Liskov (LSP)
Las implementaciones de pago (`CreditCardPayment`, `PayPalPayment`) son intercambiables.
* El servicio confía en el contrato de `PaymentProcessor`. Cualquiera de las implementaciones puede sustituir a la otra sin romper la lógica del servicio.

### 4. Principio de Segregación de Interfaz (ISP)
Interfaces definidas y específicas.
* `NotificationService` define un contrato mínimo (`send`), evitando obligar a las implementaciones (como SMS) a soportar métodos irrelevantes (como adjuntos de correo).

### 5. Principio de Inversión de Dependencias (DIP)
Desacoplamiento de módulos.
* El módulo de alto nivel `OrderService` no depende de clases concretas de bajo nivel.
* Depende exclusivamente de abstracciones (Interfaces).
* Spring Boot gestiona la Inyección de Dependencias.

### 6. Separación de Lógica de Negocio
La lógica central (reglas de descuento, flujo de proceso) reside únicamente en `OrderService`, separada completamente de la capa de presentación (`OrderController`) y la capa de datos (`OrderRepository`).

## Cómo Ejecutar

1.  Importar el proyecto en IntelliJ IDEA como proyecto Maven.
2.  Asegurarse de usar JDK 17 o superior.
3.  Ejecutar la clase `SolidApplication`.
4.  Verificar la salida en la consola, que mostrará el flujo de ejecución paso a paso.