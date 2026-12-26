package com.example.springConfigurations.payment;

import org.springframework.stereotype.Component;

@Component
public class paymentService {
    public void processPayment() {
        System.out.println("Processing payment...");
    }
}
