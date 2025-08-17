package com.excelr.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Mobiles {
	
	@Id
	private int mobileno;
	private String mname;
	private String cname;
	private int ram_size;
	private int rom_size;
	private String os_name;
	private String processor_name;	
	private long imei_no;
	private double price;
	private int f_cam;
	private int b_cam;
	
		
	public Mobiles() {
		super();
	}
	public Mobiles(int mobileno, String mname, String cname, int ram_size, int rom_size, String os_name,
			String processor_name, long imei_no, double price, int f_cam, int b_cam) {
		super();
		this.mobileno = mobileno;
		this.mname = mname;
		this.cname = cname;
		this.ram_size = ram_size;
		this.rom_size = rom_size;
		this.os_name = os_name;
		this.processor_name = processor_name;
		this.imei_no = imei_no;
		this.price = price;
		this.f_cam = f_cam;
		this.b_cam = b_cam;
	}
	public int getMobileno() {
		return mobileno;
	}
	public void setMobileno(int mobileno) {
		this.mobileno = mobileno;
	}
	public String getMname() {
		return mname;
	}
	public void setMname(String mname) {
		this.mname = mname;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public int getRam_size() {
		return ram_size;
	}
	public void setRam_size(int ram_size) {
		this.ram_size = ram_size;
	}
	public int getRom_size() {
		return rom_size;
	}
	public void setRom_size(int rom_size) {
		this.rom_size = rom_size;
	}
	public String getOs_name() {
		return os_name;
	}
	public void setOs_name(String os_name) {
		this.os_name = os_name;
	}
	public String getProcessor_name() {
		return processor_name;
	}
	public void setProcessor_name(String processor_name) {
		this.processor_name = processor_name;
	}
	public long getImei_no() {
		return imei_no;
	}
	public void setImei_no(long imei_no) {
		this.imei_no = imei_no;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getF_cam() {
		return f_cam;
	}
	public void setF_cam(int f_cam) {
		this.f_cam = f_cam;
	}
	public int getB_cam() {
		return b_cam;
	}
	public void setB_cam(int b_cam) {
		this.b_cam = b_cam;
	}
	@Override
	public String toString() {
		return "Mobiles [mobileno=" + mobileno + ", mname=" + mname + ", cname=" + cname + ", ram_size=" + ram_size
				+ ", rom_size=" + rom_size + ", os_name=" + os_name + ", processor_name=" + processor_name
				+ ", imei_no=" + imei_no + ", price=" + price + ", f_cam=" + f_cam + ", b_cam=" + b_cam + "]";
	}
	
	
	

}
