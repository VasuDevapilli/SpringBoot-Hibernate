package com.mobile;

import org.hibernate.*;
import org.hibernate.cfg.*;
     

public class MobileTest {

	public static void main(String[] args) {
		Configuration cfg=new Configuration();
		cfg.configure("com/mobile/hibernate.cfg.xml");
		SessionFactory factory=cfg.buildSessionFactory();
		Session session=factory.openSession();
		Mobile m1=new Mobile(3,"vivo","vivo","Anroid","2gb","kitcat",15000.99,1556769);
		Transaction ts=session.beginTransaction();
		session.save(m1);
		ts.commit();
		System.out.println("1 table created and record inserted");
		session.close();
		factory.close();


	}

}
