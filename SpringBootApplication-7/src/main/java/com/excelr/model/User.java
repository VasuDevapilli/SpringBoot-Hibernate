package com.excelr.model;

public class User {
	
	private String name;
	private String password;
	private String email;
	private String gender;
	private String address;
	private String mobile_no;
	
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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getMobile_no() {
		return mobile_no;
	}

	public void setMobile_no(String mobile_no) {
		this.mobile_no = mobile_no;
	}

	public User(String name, String password, String email, String gender, String address, String mobile_no) {
		super();
		this.name = name;
		this.password = password;
		this.email = email;
		this.gender = gender;
		this.address = address;
		this.mobile_no = mobile_no;
	}

	@Override
	public String toString() {
		return "User []";
	}
	
	

}
