package com.excelr.service;

import java.util.List;

import com.excelr.model.Employe;

public interface EmployeService {
	
	public Employe saveEmploye(Employe employe);
	public Employe updateEmploye(Employe employe);
	public Employe getOneEmploye(int empid);
	public void deleteEmploye(int  empid);
	public List<Employe> getAllEmployes();
	


}
