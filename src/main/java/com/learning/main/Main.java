package com.learning.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {

		Employee e = new Employee("Vikas", "Male", 60000);

		Configuration cfg = new Configuration().configure("hibernate.cfg12.xml");

		SessionFactory sessionFactory = cfg.buildSessionFactory();

		Session session = sessionFactory.openSession();
		
		Transaction transaction = session.beginTransaction();

		session.persist(e);

		transaction.commit();
		
		
	}

}
