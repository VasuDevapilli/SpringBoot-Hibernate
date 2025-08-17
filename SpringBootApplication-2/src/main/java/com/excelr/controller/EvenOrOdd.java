package com.excelr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EvenOrOdd {
	
	@RequestMapping("/")
	public String numberCheck() {
		return "number";
	}
	@RequestMapping("req1")
	public String printNumber(@RequestParam int num,ModelMap model) {
		
		model.put("number",num);
		
		String messagevalue=null;
		
		if (num % 2 == 0) {
		    messagevalue = num +"is even";
		    } 
		else {
			messagevalue = num +"is odd";
		    }
		model.put("message", messagevalue);
		 return"result";

	}

}
