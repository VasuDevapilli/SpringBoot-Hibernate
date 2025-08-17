package com.excelr;


import org.hibernate.*;
import org.hibernate.cfg.*;

public class ProductCreateInsert{
	public static void main(String[] args) {
		
	
	Configuration cfg = new Configuration();
	cfg.configure("com/excelr/hibernate.cfg.xml"); 
	SessionFactory factory = cfg.buildSessionFactory();
	Session session = factory.openSession();
	Product p1 = new Product (102,"mac",223000);
	Transaction tx = session.beginTransaction();
	session.save(p1);
	
	tx.commit();
	System.out.println("New table.....!!");
	session.close();
	factory.close();

	
}
}