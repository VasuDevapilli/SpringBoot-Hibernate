package com.excelr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegController {
	
	public String regPage() {
		
		return"reg";
	}
	
	@RequestMapping("/req1")
	public String regValues(RequestParam String uname ,RequestParam String pass) {
		
	}
	
	
}