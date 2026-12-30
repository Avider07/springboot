//package com.example.springConfigurations;
//
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.system.CapturedOutput;
//import org.springframework.boot.test.system.OutputCaptureExtension;
//import com.example.springConfigurations.config.paymentProperties;
//import com.example.springConfigurations.payment.paymentService;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
//@SpringBootTest
//@ExtendWith(OutputCaptureExtension.class)
//class SpringConfigurationsApplicationTests {
//
//	@Autowired
//	private paymentProperties properties;
//
//	@Autowired
////	private paymentService service;
//
//	@Test
//	void contextLoads() {
//	}
//
//	@Test
//	void paymentSettingsAreBoundAndUsed(CapturedOutput output) {
//		assertEquals("GPay", properties.getType());
//		assertEquals(3, properties.getRetryCount());
//		assertTrue(properties.isEnabled());
//		assertEquals(30, properties.getTimeout());
//		assertEquals("GPay", service.getType());
//
//		service.printPaymentDetails();
//		assertTrue(output.getOut().contains("Payment Type: GPay"));
//		assertTrue(output.getOut().contains("Retry Count: 3"));
//		assertTrue(output.getOut().contains("Payment Enabled: true"));
//		assertTrue(output.getOut().contains("Timeout: 30"));
//	}
//}
