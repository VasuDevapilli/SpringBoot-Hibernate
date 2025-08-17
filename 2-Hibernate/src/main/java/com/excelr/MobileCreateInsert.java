package com.excelr;

import org.hibernate.*;
import org.hibernate.cfg.*;

public class MobileCreateInsert {
	public static void main(String[] args) {
		
		
		Configuration cfg = new Configuration();
		cfg.configure("com/excelr/hibernate.cfg.xml"); 
		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();
		Mobile p1 = new Mobile (98756464,"y2","Redmi","Snapdragon","8gb","Micro",45000,78945612);
		Transaction tx = session.beginTransaction();
		session.save(p1);
		
		tx.commit();
		System.out.println("New table.....!!");
		session.close();
		factory.close();
	}
}
