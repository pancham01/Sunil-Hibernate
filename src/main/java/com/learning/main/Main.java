package com.learning.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {

		Employee e = new Employee();

		SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction transaction = session.beginTransaction();

		session.persist(e);
		
//		transaction.commit();
		
		Employee employee = session.find(Employee.class, 11);

		System.out.println(employee);
		
//		session.load(e, 1);
//
//		System.out.println(e);

		sessionFactory.close();

	}

}
