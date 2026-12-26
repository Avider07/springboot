package com.example.springConfigurations.order;

import com.example.springConfigurations.payment.paymentService;
import org.springframework.stereotype.Component;

@Component
public class orderService {
    private paymentService paymentService;
    public orderService (paymentService paymentService) {
        this.paymentService = paymentService;
    }
    public void placeOrder() {
        System.out.println("Placing order...");
        paymentService.processPayment();
    }
}
