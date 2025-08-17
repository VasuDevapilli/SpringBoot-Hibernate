package com.excelr;

import org.hibernate.*;
import org.hibernate.cfg.*;


public class MobileCreateInsert {
	public static void main(String[] args) {
		
		
		Configuration cfg=new Configuration();
		cfg.configure("Com/mobile/hibernate.cfg.xml");
		SessionFactory factory=cfg.buildSessionFactory();
		Session session=factory.openSession();
		Mobile m1=new Mobile(1,"Samsungs24","samsung","Android","16MB","Android",50000.99,8769);
		Transaction ts=session.beginTransaction();
		session.save(m1);
		ts.commit();
		System.out.println("1 table created and record inserted");
		session.close();
		factory.close();

	}



}

