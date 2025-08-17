package com.excelr.service;

import java.util.List;

import com.excelr.model.Employee;



public interface EmployeeService {

	public Employee saveEmps(Employee emp);
	public Employee updateEmp(Employee emp, int empNo);
	public Employee getOneEmploye(int id);
	public void deleteEmp(int empNo);
	public List<Employee> getAllEmps() ;
}
