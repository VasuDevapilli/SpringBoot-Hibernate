package com.excelr.service;

import java.util.List;

import com.excelr.model.Employe;



public interface EmployeService {
	
	public Employe saveEmps(Employe emp);
	public List<Employe> getAllEmps();
	public void deleteEmp(int empid);
	public Employe updateEmp(Employe emp, int empid);
}
