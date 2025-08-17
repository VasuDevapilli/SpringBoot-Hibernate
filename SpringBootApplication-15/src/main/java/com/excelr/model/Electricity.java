package com.excelr.model;

import org.springframework.boot.autoconfigure.web.WebProperties.Resources.Chain.Strategy;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Electricity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int cid;
	private String cname;
	private int currentr;
	private int previousr;
	public Electricity() {
		super();
	}
	public Electricity(int cid, String cname, int currentr, int previousr) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.currentr = currentr;
		this.previousr = previousr;
	}
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public int getCurrentr() {
		return currentr;
	}
	public void setCurrentr(int currentr) {
		this.currentr = currentr;
	}
	public int getPreviousr() {
		return previousr;
	}
	public void setPreviousr(int previousr) {
		this.previousr = previousr;
	}
	@Override
	public String toString() {
		return "Electricity [cid=" + cid + ", cname=" + cname + ", currentr=" + currentr + ", previousr=" + previousr
				+ "]";
	}
	
	
	
	

}
