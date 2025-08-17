package com.excelr.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String productname;
	private String producttype;
	private String productcategory;
	private int productprice;
	public Product() {
		super();
	}
	public Product(int id, String productname, String producttype, String productcategory, int productprice) {
		super();
		this.id = id;
		this.productname = productname;
		this.producttype = producttype;
		this.productcategory = productcategory;
		this.productprice = productprice;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public String getProducttype() {
		return producttype;
	}
	public void setProducttype(String producttype) {
		this.producttype = producttype;
	}
	public String getProductcategory() {
		return productcategory;
	}
	public void setProductcategory(String productcategory) {
		this.productcategory = productcategory;
	}
	public int getProductprice() {
		return productprice;
	}
	public void setProductprice(int productprice) {
		this.productprice = productprice;
	}
	@Override
	public String toString() {
		return "Product [id=" + id + ", productname=" + productname + ", producttype=" + producttype
				+ ", productcategory=" + productcategory + ", productprice=" + productprice + "]";
	}

}
