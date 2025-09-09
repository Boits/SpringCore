package org.example2.autowired_interface.impl;

import org.example2.autowired_interface.PaymentService;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2) // Второй по приоритету - Используется, когда внедряем List<PaymentService> paymentServices (Solution 3)
public class PayPalPaymentService implements PaymentService {
    @Override
    public void processPayment() {
        System.out.println("processPayment() в PayPalPaymentService");
    }
}
