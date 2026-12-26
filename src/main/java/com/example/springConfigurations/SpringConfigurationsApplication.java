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
		// this method is same as applicationContext it creates an ioc container and registers all the beans in the spring ioc container and also starts the spring boot application

		// rather than using the above method we can also create an ioc container using the below method

		ApplicationContext context= SpringApplication.run(SpringConfigurationsApplication.class, args); //this method is same as applicationContext it creates an ioc container and registers all the beans in the spring ioc container and also starts the spring boot application

		paymentService paymentService= context.getBean(paymentService.class); //this method is used to get the bean from the spring ioc container using the class name of the bean

		orderService orderService=context.getBean(orderService.class); //this method is used to get the bean from the spring ioc container using the class name of the bean
		orderService.placeOrder();

		//but we dont want this approach of creating bean from ioc container , so we want that our application should call the bean by itself

		//@springbootApplication annotation behinf the screne uses different annotaions like @configuration ,
		// @componentScan , @enableAutoConfiguration to create the ioc container and register the beans in the spring ioc container and also starts the spring boot application

		//@autocongfiguration annotation is used to enable the auto configuration of the spring boot application , it tells spring boot to automatically configure the application based on the dependencies present in the classpath, for example if you had external dependencies like spring web which starts the tomcatserver andetc dependencies we dont have to manually create the bean by using auto configuration annotation spring boot will automatically create the bean for us and register it in the spring ioc container








	}



}
