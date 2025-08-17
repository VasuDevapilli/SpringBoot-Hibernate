package com.excelr.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.excelr.model.Employe;

import com.excelr.service.EmployeServiceImp;

@Controller
public class EmployeController {
	

	@Autowired EmployeServiceImp serv;
	  
	@RequestMapping("/")
	public String homePage() {
		return ("home");
	}
	
	
	@RequestMapping("/addemploye")
	public String addForm() {
		return("employe_reg");
	}
	
	
	@RequestMapping("/submit")
	public String saveEmployeData(Employe employe ,ModelMap model) {
		Employe saveData = serv.saveEmploye(employe);
		return("Success");
	}
	
	@RequestMapping("/viewAllEmploye")
	public String getAll(ModelMap model) {
		model.put("employes", serv.getAllEmployes());
		return ("viewemployes");
	}
	
	@RequestMapping("/delete/{eid}")
	public String delete(@PathVariable int eid) {
		return("redirect:/viewAllEmploye");
	}

	@RequestMapping("/editEmploye/{eid}")
	public String editPage(@PathVariable int eid, ModelMap model) {
		model.put("command", serv.getOneEmploye(eid));
		return "editForm";
	}
	
	@RequestMapping("/updateandsave")
	public String updateAndSaveDeatils(Employe employe, ModelMap model) {
		Employe saveData = serv.updateEmploye(employe);
		return "redirect:/viewAllUsers";
	}
}
