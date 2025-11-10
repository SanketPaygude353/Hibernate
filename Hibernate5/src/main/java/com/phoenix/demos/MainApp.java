package com.phoenix.demos;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class MainApp {

	public static void main(String[] a)
	{
		Session ses = new Configuration().configure("config.xml").buildSessionFactory().openSession();
		
		Transaction tr =ses.beginTransaction();
		
		
//		//Section 1: JPA code
		
		CriteriaBuilder builder = ses.getCriteriaBuilder();
		CriteriaQuery<City> jpaQuery = builder.createQuery(City.class);
		Root<City> base = jpaQuery.from(City.class);
		
//		// select * from city
		
//		jpaQuery.select(base)
//		.where(builder.gt(base.get("population"), 10000));
		
		jpaQuery.select(base)
		.where(builder.and(builder.gt(base.get("population"), 10000), builder.equal(base.get("code"), "NLD")));
//		//Section 2:Hibernate code
		Query<City> ormQuery = ses.createQuery(jpaQuery);
		
		List<City> cities = ormQuery.getResultList();
		
		for ( City ref : cities) {
			System.out.println(ref.cityName + ":     "+ ref.getPopulation());
		}
		System.out.println("Size: "+cities.size());
		tr.commit();
		ses.close(); 
		
	}
}
