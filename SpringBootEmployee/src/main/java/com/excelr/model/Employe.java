package com.excelr.model;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employe {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int empid;
	private String empname;
	private String designation;
	private int salary;
	public Employe(int empid, String empname, String designation, int salary) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.designation = designation;
		this.salary = salary;
	}
	public Employe() {
		super();
	}
	@Override
	public String toString() {
		return "Employe [empid=" + empid + ", empname=" + empname + ", designation=" + designation + ", salary="
				+ salary + "]";
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	

}
