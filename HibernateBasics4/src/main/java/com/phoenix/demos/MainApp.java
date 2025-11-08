package com.phoenix.demos;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

	
	public static void main(String[] a) {
		
		Session ses = new Configuration().configure("config.xml").buildSessionFactory().openSession();
		
		Transaction tr = ses.beginTransaction();
		
		Employee e1 = new SalesManager(1,"X", 1234, 1000);
		Employee e2 = new Developer(2,"Y", 4321, "java");
		Employee e3 = new DeclarativeDeveloper(3,"Z", 4232, "Java", "erlang");
		
		
		ses.persist(e1);
		ses.persist(e2);
		ses.persist(e3);
		
		tr.commit();
		ses.close();
	}
	
}
