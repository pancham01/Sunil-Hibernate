package com.learning.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {

		Employee e = new Employee("Abhishek", "Male", 60000);


		SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

		Session session = sessionFactory.openSession();
		
		Transaction transaction = session.beginTransaction();

		session.persist(e);

		transaction.commit();
		
		
	}

}
