package com.phoenix.demos;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {
	
	public static void main(String[] a) {
		
		Student s1 = new Student(1,"Chetan");
		Configuration cfg = new Configuration();
		cfg.configure("config.xml");
		
		SessionFactory factory = cfg.buildSessionFactory(); 
		Session ses = factory.openSession();
		
		Transaction tr =ses.beginTransaction();
		ses.persist(s1);
		tr.commit();
		ses.close();
		
 	}
	
}
