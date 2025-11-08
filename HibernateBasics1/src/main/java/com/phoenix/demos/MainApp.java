package com.phoenix.demos;

import java.io.ObjectInputFilter.Config;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class MainApp {
	
	public static void main(String[] a) {
		
		Employee e1 = new Employee(11,"Aditya", 100000);
		Configuration cfg = new Configuration();
		cfg.configure("config.xml");
		
		SessionFactory factory = cfg.buildSessionFactory();
		Session ses = factory.openSession();
		
		Transaction tr = ses.beginTransaction();
	//	ses.persist(e1); to add data
		
		Employee ref = ses.getReference(Employee.class, 12);
		
//		System.out.println(ref.getName()); //to display data
//		ref.setName("Jaydip");             //to update data
//		System.out.println(ref.getName());
		ses.remove(ref);                   //to delete record
		tr.commit();
		ses.close();
		
	}
	
}
