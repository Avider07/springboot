package com.example.springConfigurations.payment;

import com.example.springConfigurations.config.paymentProperties;
import org.springframework.stereotype.Component;

@Component
public class paymentService {


    //using the paymentProperties class to access the properties defined in the application.properties file. The paymentProperties class is injected into the paymentService class using constructor injection. This allows the paymentService class to access the properties defined in the application.properties file via the paymentProperties class.
    private final paymentProperties properties;

    public paymentService(paymentProperties properties) {
        this.properties = properties;
    }

    public String getType() {
        return properties.getType();
    }

    public void setType(String type) {
        properties.setType(type);
        System.out.println("Payment type set to: " + type);
    }

    public int getRetryCount(int retryCount)
    {
        properties.setRetryCount(retryCount);

        System.out.println("Retry count set to: " + retryCount);
        return retryCount;
    }

    public void setRetryCount(int retryCount) {
        properties.setRetryCount(retryCount);
    }

    public void printPaymentDetails() {
        System.out.println("Payment Type: " + properties.getType());
        System.out.println("Retry Count: " + properties.getRetryCount());
        System.out.println("Payment Enabled: " + properties.isEnabled());
        System.out.println("Timeout: " + properties.getTimeout());
    }
    public void processPayment() {
        System.out.println("Processing payment...");
    }
}
