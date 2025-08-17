package com.excelr;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;

public class Logic {

	public static void main(String[] args) {
		AnnotationConfiguration cfg=new AnnotationConfiguration();
		cfg.configure("com/excelr/hibernate.cfg.xml");
		SessionFactory factory=cfg.buildSessionFactory();
		Session session=factory.openSession();		

	      Vendor v=new Vendor();

	 v.setVendorId(100);
     v.setVendorName("Excler");

     Customers c1=new Customers();
     c1.setCustomerId(500);
     c1.setCustomerName("atul");

     Customers c2=new Customers();
     c2.setCustomerId(501);
     c2.setCustomerName("Ankur");

     Set s=new HashSet();
     s.add(c1);
     s.add(c2);

     v.setChildren(s);

     Transaction tx=session.beginTransaction();
          session.save(v);
     tx.commit();

	session.close();
	System.out.println("One to Many Annotatios Done...!!!!!!");
	factory.close();

	}

}