package com.excelr.model;

import org.springframework.boot.autoconfigure.web.WebProperties.Resources.Chain.Strategy;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	int EmpId;
	String Empname;
	String desgination;
	double salary;
	public Employee(int empId, String empname, String desgination, double salary) {
		super();
		EmpId = empId;
		Empname = empname;
		this.desgination = desgination;
		this.salary = salary;
	}
	public Employee() {
		super();
	}
	public int getEmpId() {
		return EmpId;
	}
	public void setEmpId(int empId) {
		EmpId = empId;
	}
	public String getEmpname() {
		return Empname;
	}
	public void setEmpname(String empname) {
		Empname = empname;
	}
	public String getDesgination() {
		return desgination;
	}
	public void setDesgination(String desgination) {
		this.desgination = desgination;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [EmpId=" + EmpId + ", Empname=" + Empname + ", desgination=" + desgination + ", salary="
				+ salary + "]";
	}
	

}
