package com.learning.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Address;
import com.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {

		Employee employee1 = new Employee("Vimal", "Male", 9000);
		employee1.setId(33);

		Address address1 = new Address( "Noida", "UP");
		
		employee1.setAddress(address1);
		
		address1.setEmployee(employee1);
		
		SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction transaction = session.beginTransaction();

		session.persist(employee1);
		session.persist(address1);

		transaction.commit();
		
		Employee employee = session.find(Employee.class, 33);
		System.out.println(employee);
		System.out.println(employee.getAddress());

		
		Address address = session.find(Address.class, 1);
		System.out.println(address);
		System.out.println(address.getEmployee());
		
		
		sessionFactory.close();

	}

}
