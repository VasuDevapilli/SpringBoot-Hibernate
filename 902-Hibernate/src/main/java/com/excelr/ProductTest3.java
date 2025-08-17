package com.excelr;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ProductTest3 {

	

			public static void main(String[] args) {
				Configuration cfg = new Configuration();
				cfg.configure("com/excelr/hibernate.cfg.xml");
				SessionFactory factory = cfg.buildSessionFactory();
				Session session = factory.openSession();
				Transaction tx = session.beginTransaction();
				Product p = (Product) session.get(Product.class, 2);
				System.out.println(p);
				p.setPid(2);
				tx.commit();
				session.close();
				factory.close();

			}

		

}