package com.excelr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Loginpage {
	
	@RequestMapping("/")
	public String loginPage() {
		return"login";
	}
	@RequestMapping("/req1")
	public String checkLogin(@RequestParam String uname,@RequestParam String pass, ModelMap model) {
		
		model.put("Username", uname);
		model.put("Password", pass);
		
		 String messagevalue =null;

		if(uname==pass) {
			messagevalue ="Logined Successfully";
		}
		else {
			messagevalue ="Wrong Password";
		}
		model.put("message", messagevalue);
		 return"result";
	}

}
