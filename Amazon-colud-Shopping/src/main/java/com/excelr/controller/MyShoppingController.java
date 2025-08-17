package com.excelr.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/shopping")
public class MyShoppingController {
	
	@Autowired RestTemplate restTemplate;
	
	@GetMapping("/test") 
	public String testMethod() {
		
		return("Welcome to Shopping");
	}
	
	public String InvokePaymentService(@PathVariable double price) {
		//String url="http://localhost:8001/payment/pay/"+price; //1st
		String url ="http://AMAZON-COLUD-PAYMENTT/payment/pay/"+price; //2nd way
		return restTemplate.getForObject(url,String.class);
		
	}

}
