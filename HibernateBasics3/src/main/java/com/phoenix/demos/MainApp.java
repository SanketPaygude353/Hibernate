package com.phoenix.demos;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

	public static void main(String[] args) {
		
		Set<Player> allPlayer = new HashSet<Player>();
		
		Team t1 = new Team(1, "MI(W)", allPlayer);
		Player p1 = new Player(1,"Harmanpreet Kaur", 30, t1);
		Player p2 = new Player(2,"Smriti Mandhna", 18, t1);
		Player p3 = new Player(3,"Amelie Kerr", 15, t1);
		
		t1.getBatters().add(p1);
		t1.getBatters().add(p2);
		t1.getBatters().add(p3);
		
		Session ses = new Configuration().configure("config.xml").buildSessionFactory().openSession();
		Transaction tr = ses.beginTransaction();
		ses.persist(t1);
		
		tr.commit();
		ses.close();
	}
}