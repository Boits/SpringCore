package org.example2.autowired_interface.impl;

import org.example2.autowired_interface.PaymentService;
import org.springframework.context.annotation.Primary;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1) // Первый по приоритету - Используется, когда внедряем List<PaymentService> paymentServices (Solution 3)
//@Primary //Solution 2
public class CreditCardPaymentService implements PaymentService {
    @Override
    public void processPayment() {
        System.out.println("processPayment() в CreditCardPaymentService");
    }
}
