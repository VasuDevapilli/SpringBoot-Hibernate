package com.excelr.contoller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BillProgram {
	
	@RequestMapping("/")
	public String billPage() {
		
		return "bill";
	}
	@RequestMapping("/req1")
	public String printInvoice(@RequestParam int num , @RequestParam String name ,@RequestParam int qan ,@RequestParam int cost,ModelMap model) {
		
		model.put("Number",num);
		model.put("Name", name);
		model.put("Quantity",qan);
		model.put("Cost", cost);
		
		String messagevalue=null;
		
		messagevalue(qan*cost);
		
		model.put("message", messagevalue);
		return "result";
		
	}
	private void messagevalue(int i) {
		// TODO Auto-generated method stub
		
	}
	

}
