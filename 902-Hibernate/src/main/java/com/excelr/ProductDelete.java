package com.excelr;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ProductDelete {
	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		cfg.configure("com/excelr/hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();
		Scanner sc = new Scanner(System.in);
		System.out.println("Rnter the delete");
		int id =sc.nextInt();
		Product p2=new Product();
		p2.setPid(id);
		Transaction ts=session.beginTransaction();
		session.delete(p2);
		ts.commit();
		System.out.println("1 record deleted");
		session.close();
		factory.close();

		
	}
}
