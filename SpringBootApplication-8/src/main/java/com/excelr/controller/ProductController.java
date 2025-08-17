package com.excelr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;

import com.excelr.model.Product;

@Controller
public class ProductController {
	

	@RequestMapping("/")
	public String productForm()
	{
		return "product";
	}
	@RequestMapping("/submit")
	
	public String productInvoice(Product product,ModelMap model)
	{
		model.put("products",product);
		double total=0.0,discount=0.0,gst=0.0,invoice_bill=0.0;
		total=product.getPrice()*product.getQuantity();
		if(total<2500) {
			discount=(total*10)/100;
		}
		else if(total>=2500 && total<5000) {
			discount=(total*15)/100;
		}
		else if(total>=5000) {
			discount=(total*23)/100;
		}
		gst=(total*18)/100;
		invoice_bill=(total-discount)+gst;
		model.put("total", total);
		model.put("dis", discount);
		model.put("gst", gst);
		model.put("invoice", invoice_bill);
		
		return "result";
	}

	
	
}
