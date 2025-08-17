package com.excelr;

public class Mobile {

	private int mobile_no;
	private String mobile_name;
	private String company_name ;
	private String os_name ;
	private String ram_name;
	private String processor_name;
	private double price ;
	private double imei_no ;
	
	public Mobile(int mobile_no, String mobile_name, String company_name, String os_name, String ram_name,
			String processor_name, double price, double imei_no) {
		super();
		this.mobile_no = mobile_no;
		this.mobile_name = mobile_name;
		this.company_name = company_name;
		this.os_name = os_name;
		this.ram_name = ram_name;
		this.processor_name = processor_name;
		this.price = price;
		this.imei_no = imei_no;
	}
	public int getMobile_no() {
		return mobile_no;
	}
	public void setMobile_no(int mobile_no) {
		this.mobile_no = mobile_no;
	}
	public String getMobile_name() {
		return mobile_name;
	}
	public void setMobile_name(String mobile_name) {
		this.mobile_name = mobile_name;
	}
	public String getCompany_name() {
		return company_name;
	}
	public void setCompany_name(String company_name) {
		this.company_name = company_name;
	}
	public String getOs_name() {
		return os_name;
	}
	public void setOs_name(String os_name) {
		this.os_name = os_name;
	}
	public String getRam_name() {
		return ram_name;
	}
	public void setRam_name(String ram_name) {
		this.ram_name = ram_name;
	}
	public String getProcessor_name() {
		return processor_name;
	}
	public void setProcessor_name(String processor_name) {
		this.processor_name = processor_name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public double getImei_no() {
		return imei_no;
	}
	public void setImei_no(double imei_no) {
		this.imei_no = imei_no;
	}

}
