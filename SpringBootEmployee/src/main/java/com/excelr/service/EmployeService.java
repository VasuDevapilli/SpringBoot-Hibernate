package com.excelr.service;

import java.util.List;

import com.excelr.model.Employe;

public interface EmployeService {
	
	public Employe saveEmploye(Employe employe);
	public Employe updateEmploye(Employe employe);
	public void deleteEmploye(int  id);
	public List<Employe> getAllEmployes();
	Employe updateEmploye(Employe employe, int empid);

}
