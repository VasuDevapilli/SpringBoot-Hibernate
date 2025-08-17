package com.excelr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class NumberController {
	
	@RequestMapping("/")
	public String bigNumber()
	{
		
		return "number";
	} 
	@RequestMapping("/req1")
	public String printBiggestNumber(@RequestParam int fnum,@RequestParam int snum,@RequestParam int tnum,ModelMap model)
	{
		model.put("Firstnumber",fnum);
		model.put("Secondnumber",snum);
		model.put("Thirdnumber",tnum);
		
		String messagevalue=null;
		if(fnum>snum && fnum>tnum)
		{
			messagevalue="First number is biggest";
		
		}
		else if(snum>tnum && snum>fnum)
		{
			messagevalue="Second number is biggest";
		
		}
		else 
		{
			messagevalue="Third number is biggest";
		
		}
		model.put("message", messagevalue);
		 return"result";
		
	}
}
