package com.example.springConfigurations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationContext;
import com.example.springConfigurations.order.orderService;
import com.example.springConfigurations.payment.paymentService;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class  SpringConfigurationsApplication {

	public static void main(String[] args) {


//	SpringApplication.run(SpringConfigurationsApplication.class, args);


		ApplicationContext applicationContext = SpringApplication.run(SpringConfigurationsApplication.class, args);

		paymentService paytm= applicationContext.getBean(paymentService.class);
//		paytm.setType("paytm");
//		paytm.getRetryCount(5);


		// Payment settings are bound from application.properties via paymentProperties.



		paytm.printPaymentDetails();
		System.out.println("application--propeties concepts branch");









	}



}
