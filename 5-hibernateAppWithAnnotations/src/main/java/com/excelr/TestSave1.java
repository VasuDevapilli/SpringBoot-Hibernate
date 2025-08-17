package com.excelr;

import org.hibernate.*;
import org.hibernate.cfg.*;

public class TestSave1 {

		public static void main( String[] args )
	    {
	    	
	    	AnnotationConfiguration cfg = new AnnotationConfiguration();
			cfg.configure("com/excelr/hibernate.cfg.xml"); 
			
			SessionFactory factory = cfg.buildSessionFactory();
			
			Session session = factory.openSession();
			
			Transaction tx = session.beginTransaction();
			
			Passenger passenger=new Passenger(502,"vasu","10am",200.00d);
			
			session.save(passenger);
			System.out.println("Passenger Object saved successfully.....!!");
			
			tx.commit();
			
			session.close();
			factory.close();
	    }

	}


