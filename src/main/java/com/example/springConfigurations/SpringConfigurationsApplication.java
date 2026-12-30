package com.example.springConfigurations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationContext;


// @SpringBootApplication(exclude = DataSourceAutoConfiguration.class) we dont need thiis now as we are uusing database

@SpringBootApplication
public class  SpringConfigurationsApplication {

	public static void main(String[] args) {


//	SpringApplication.run(SpringConfigurationsApplication.class, args);


		ApplicationContext applicationContext = SpringApplication.run(SpringConfigurationsApplication.class, args);


		System.out.println("application--propeties concepts branch");









	}



}
