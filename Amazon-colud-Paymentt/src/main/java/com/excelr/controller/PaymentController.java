package com.excelr.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	
	@GetMapping("/test")
	public String testEndPoint() {
		return"Welcome to PAyment rest Api";
	}
	@GetMapping("/pay/{price}")
	public String payGateWay(@PathVariable double price) {
		return"your payment"+price+"Successfully ";
	}

}
