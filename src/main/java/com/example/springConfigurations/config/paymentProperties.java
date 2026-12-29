package com.example.springConfigurations.config;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;



//it is used to bind the properties defined in the application.properties file to a Java class. The prefix attribute specifies the prefix of the properties that should be bound to this class. In this case, it binds properties with the prefix payment-service to the fields of this class.

@Component
@ConfigurationProperties(prefix = "payment-service")
public class paymentProperties {
    private String type;
    private int retryCount;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }

    public boolean isEnabled() {
        return isEnabled;
    }

    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
    }

    public int getTimeout() {
        return timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    private boolean isEnabled;
    private int timeout;
}
