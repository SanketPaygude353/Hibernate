package com.phoenix.demos;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class MainApp {

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1, "Adi", new CustomDate(11,11,11));
		
		
//		Configuration cfg = new Configuration();
//		cfg.configure("config.xml");
//		SessionFactory factory = cfg.buildSessionFactory();
//		Session ses = factory.openSession();
		
		
		Session ses = new Configuration().configure("config.xml").buildSessionFactory().openSession();
		
		Transaction tr = ses.beginTransaction();
		
		ses.persist(e1);
		tr.commit();
		ses.close();
		
		
	}

}
