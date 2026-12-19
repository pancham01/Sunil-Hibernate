package com.learning.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {

		Employee e = new Employee();

		SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction transaction = session.beginTransaction();

//		session.persist(e);

//		Employee employee = session.find(Employee.class, 11);
//
//		System.out.println(employee);

//		session.load(e, 1);
//
//		System.out.println(e);

//		Query query = session.createQuery("from hclemp",Employee.class);

//		List list = query.getResultList();

//		System.out.println(list);

//		query.setFirstResult(3);
//		query.setMaxResults(5);

//		List list = query.list();
//		System.out.println(list);

//		MutationQuery mutationQuery = session.createMutationQuery("update hclemp set name = :n where id = :i");
//		
//		mutationQuery.setParameter("n", "Pradhan Ji");
//		mutationQuery.setParameter("i", 6);
//		
//		mutationQuery.executeUpdate();

//		MutationQuery mutationQuery = session.createMutationQuery("delete from hclemp where id = :i");
//
//		mutationQuery.setParameter("i", 10);
//
//		mutationQuery.executeUpdate();

//		transaction.commit();
		
		
		

		Query query = session.createQuery("select max(name) from hclemp");

		List list = query.getResultList();

		System.out.println(list);


		sessionFactory.close();

	}

}
