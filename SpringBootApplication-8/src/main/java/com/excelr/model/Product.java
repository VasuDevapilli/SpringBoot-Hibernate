package com.excelr.model;

public class Product {
	
		private int pid;
		private String cname;
		private long mobile_no;
		private String productname;
		private double price;
		private int quantity;
		//PDC+PPC+PSM+PGM+toString()
		public Product() {
			super();
		}
		public Product(int pid, String cname, long mobile_no, String productname, double price, int quantity) {
			super();
			this.pid = pid;
			this.cname = cname;
			this.mobile_no = mobile_no;
			this.productname = productname;
			this.price = price;
			this.quantity = quantity;
		}
		public int getPid() {
			return pid;
		}
		public void setPid(int pid) {
			this.pid = pid;
		}
		public String getCname() {
			return cname;
		}
		public void setCname(String cname) {
			this.cname = cname;
		}
		public long getMobile_no() {
			return mobile_no;
		}
		public void setMobile_no(long mobile_no) {
			this.mobile_no = mobile_no;
		}
		public String getProductname() {
			return productname;
		}
		public void setProductname(String productname) {
			this.productname = productname;
		}
		public double getPrice() {
			return price;
		}
		public void setPrice(double price) {
			this.price = price;
		}
		public int getQuantity() {
			return quantity;
		}
		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}


	}
