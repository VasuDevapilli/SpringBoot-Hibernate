package com.excelr.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employe {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empid;
    private String empname;
    private String department;
    private double salary;
	public Employe() {
		super();
	}
	public Employe(Long empid, String empname, String department, double salary) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.department = department;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employe [empid=" + empid + ", empname=" + empname + ", department=" + department + ", salary=" + salary
				+ "]";
	}
	public Long getEmpid() {
		return empid;
	}
	public void setEmpid(Long empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
    
    
}
