package com.excelr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InvoiceController {
	
	@RequestMapping("/")
	public String empReg() {
		
		return"invoice";
	}
	@RequestMapping("/req1")
	public String empInvoice(@RequestParam int eno ,@RequestParam String name, @RequestParam int salary , ModelMap model) {
		model.put("Enumber", eno);
		model.put("Ename", name);
		model.put("Esalary", salary);
		
		double ta = 0.0;
		double da = 0.0;
		double pf = 0.0;
		double grossSal =0.0;
		double netSal =0.0;

		if (salary < 30000) {
		    ta = salary * 0.09;
		    da = salary * 0.11;
		    pf = salary * 0.17;
		} else if (salary >= 30000 && salary < 60000) {
		    ta = salary * 0.11;
		    da = salary * 0.1925;
		} else if (salary >= 60000) {
		   ta = salary * 0.13;
		    da = salary * 0.19;
		}

		grossSal =salary+ta+da+pf;
		netSal = grossSal-pf;
		
		model.put("ta", ta);
		model.put("da", da);
		model.put("pf", pf);
		model.put("grossSal", grossSal);
		model.put("netsalary", netSal);
		
		return"result";
		
		
			}
	

}
