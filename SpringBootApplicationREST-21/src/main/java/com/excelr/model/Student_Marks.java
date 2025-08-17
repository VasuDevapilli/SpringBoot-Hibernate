package com.excelr.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student_Marks {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int sid;
	private String f_name;
	private String l_name;
	private int sub1;
	private int sub2;
	private int sub3;
	private double total;
	private double percentage ;
	private String grade ;
	public Student_Marks() {
		super();
	}
	public Student_Marks(int sid, String f_name, String l_name, int sub1, int sub2, int sub3, double total,
			double percentage, String grade) {
		super();
		this.sid = sid;
		this.f_name = f_name;
		this.l_name = l_name;
		this.sub1 = sub1;
		this.sub2 = sub2;
		this.sub3 = sub3;
		this.total = total;
		this.percentage = percentage;
		this.grade = grade;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getF_name() {
		return f_name;
	}
	public void setF_name(String f_name) {
		this.f_name = f_name;
	}
	public String getL_name() {
		return l_name;
	}
	public void setL_name(String l_name) {
		this.l_name = l_name;
	}
	public int getSub1() {
		return sub1;
	}
	public void setSub1(int sub1) {
		this.sub1 = sub1;
	}
	public int getSub2() {
		return sub2;
	}
	public void setSub2(int sub2) {
		this.sub2 = sub2;
	}
	public int getSub3() {
		return sub3;
	}
	public void setSub3(int sub3) {
		this.sub3 = sub3;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
	public double getPercentage() {
		return percentage;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	@Override
	public String toString() {
		return "Student_Marks [sid=" + sid + ", f_name=" + f_name + ", l_name=" + l_name + ", sub1=" + sub1 + ", sub2="
				+ sub2 + ", sub3=" + sub3 + ", total=" + total + ", percentage=" + percentage + ", grade=" + grade
				+ "]";
	}
	
	
}
