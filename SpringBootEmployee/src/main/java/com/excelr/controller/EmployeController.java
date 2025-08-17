package com.excelr.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.excelr.model.Employe;
import com.excelr.service.EmployeServiceImp;

@RestController
public class EmployeController {
	
	 @Autowired EmployeServiceImp service;
	
	@PostMapping("/register")
	public String registerdetails(@RequestBody Employe employe) {
				
				Employe savedata=service.saveEmploye(employe);
				String message=null;
				if(savedata!=null) {
					message="Data Saved Succesfully...";
				}
				else {
					message="Data Not Saved....";
				}		
				return message;				
			}	
			
	@GetMapping("/getAll")
	public List<Employe> saveAll(Employe employe,ModelMap model) {		
		List<Employe> saveall=service.getAllEmployes();
		return saveall;
		
	}	
	@DeleteMapping("/delete/{empid}")
	public void deleteEmp(@PathVariable int empid) {
		service.deleteEmploye(empid);		
	}	
	@PutMapping("update/{empid}")
	public Employe updaterecord(@RequestBody Employe employe,@PathVariable int empid) {
		Employe update=service.updateEmploye(employe,empid);
		return update ;
	}
	

}
