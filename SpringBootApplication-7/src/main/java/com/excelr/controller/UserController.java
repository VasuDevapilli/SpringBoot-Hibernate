package com.excelr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;

import com.excelr.model.User;

@Controller
public class UserController {
	
	public String regForm() {
		return "reg";
	}

	public String regFormDegitial(User user,ModelMap model)
	{
		model.put("users", user);
		
		return"result";
	}
}
