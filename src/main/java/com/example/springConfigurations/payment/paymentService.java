package com.example.springConfigurations.payment;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class paymentService {

    @Value("${paymentService.type}")     // Injecting the value of paymentService.type from application.properties
    private String type;
    @Value("${paymentService.retry-count}")     // Injecting the value of paymentService.retry-count from application.properties

    //passing values from @value annotation to the variables is ohkk but for passing to various number of variables we can use @ConfigurationProperties annotation to pass the values from application.properties file to the variables in the class and for that we need to create a separate class with @ConfigurationProperties annotation and then we can use that class in this class to get the values from application.properties file and set it to the variables in this class.

    private int retryCount;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
        System.out.println("Payment type set to: " + type);
    }

    public int getRetryCount(int retryCount)
    {
        this.retryCount=retryCount;

        System.out.println("Retry count set to: " + retryCount);
        return retryCount;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }

    public void printPaymentDetails() {
        System.out.println("Payment Type: " + type);
        System.out.println("Retry Count: " + retryCount);
    }
    public void processPayment() {
        System.out.println("Processing payment...");
    }
}
