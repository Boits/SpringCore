package org.example2.autowired_interface;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class OrderService {

    /**
     * Problem
     */
//    @Autowired
//    private PaymentService paymentService; // NoUniqueBeanDefinitionException! Несколько реализаций PaymentService

    /**
     * Solution 1
     */
    @Autowired
    @Qualifier("creditCardPaymentService") // Указываем конкретную реализацию
    private PaymentService paymentService;

    //or

//    private PaymentService paymentService;
//
//    @Autowired
//    public OrderService(@Qualifier("creditCardPaymentService") PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

    /**
     * Solution 2
     * @Primary над одним из классов Impl, тогда она будет использоваться по умолчанию
     */

    /**
     * Solution 3
     * Внедрение списка бинов (если нужны все реализации)
     * Если нужны все реализации интерфейса, можно инжектировать список.
     */
//    private final List<PaymentService> paymentServices;
//
//    @Autowired
//    public OrderService(List<PaymentService> paymentServices) {
//        this.paymentServices = paymentServices;
//    }
//
//    public void processAllPayments() {
//        for (PaymentService service : paymentServices) {
//            service.processPayment();
//        }
//    }


    @Value("#{{1, 2, 3, 4, 5, 6}}")
    private int[] intArray;
    @Autowired
    private Object[] arrayObjects1;
    @Autowired
    private Object[] arrayObjects2;
//    @Autowired
//    private int[] с; //Нельзя

    //    @Autowired
    //or
    @Value("#{{1, 2, 3, 4, 5}}")
    private List<Integer> list;
}
