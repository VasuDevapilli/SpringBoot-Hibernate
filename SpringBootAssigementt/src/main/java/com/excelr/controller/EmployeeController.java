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
public class EmployeeController {
	
	@Autowired EmployeServiceImp service;
	@PostMapping("/register")
	public String registerdetails(@RequestBody Employe emp) {
				
				Employe savedata=service.saveEmps(emp);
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
	public List<Employe> saveAll(Employe emp,ModelMap model) {		
		List<Employe> saveall=service.getAllEmps();
		return saveall;
		
	}	
	@DeleteMapping("/delete/{empNo}")
	public void deleteEmp(@PathVariable int empNo) {
		service.deleteEmp(empNo);		
	}	
	@PutMapping("update/{empNo}")
	public Employe updaterecord(@RequestBody Employe emp,@PathVariable int empid) {
		Employe update=service.updateEmp(emp, empid);
		return update;

	}

}
