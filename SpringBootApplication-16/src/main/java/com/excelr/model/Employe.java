package com.excelr.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employe {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int eid;
	private String name;
	private String password;
	private String email;
	private String gender;
	private double mobile_no;
	private String state;
	private String country;
	private String address;
	public Employe() {
		super();
	}
	public Employe(int eid, String name, String password, String email, String gender, double mobile_no, String state,
			String country, String address) {
		super();
		this.eid = eid;
		this.name = name;
		this.password = password;
		this.email = email;
		this.gender = gender;
		this.mobile_no = mobile_no;
		this.state = state;
		this.country = country;
		this.address  = address;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public double getMobile_no() {
		return mobile_no;
	}
	public void setMobile_no(double mobile_no) {
		this.mobile_no = mobile_no;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address  = address;
	}
	@Override
	public String toString() {
		return "Employe [eid=" + eid + ", name=" + name + ", password=" + password + ", email=" + email + ", gender="
				+ gender + ", mobile_no=" + mobile_no + ", state=" + state + ", country=" + country + ", Address="
				+ address + "]";
	}
	
	

}
