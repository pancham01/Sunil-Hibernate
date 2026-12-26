package com.learning.main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Address;
import com.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {

		Employee employee1 = new Employee("Kamla", "Male", 9000);

		Address address1 = new Address( "Meerut", "UP");
		Address address2 = new Address( "GZB", "UP");
		Address address3 = new Address( "Gurgaon", "HR");
		Address address4 = new Address( "Noida", "UP");
		
		address1.setEmployee(employee1);
		address2.setEmployee(employee1);
		address3.setEmployee(employee1);
		address4.setEmployee(employee1);
		
		List<Address> listOfAdds = List.of(address1,address2,address3,address4);
		employee1.setAddress(listOfAdds);
		
		
		SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction transaction = session.beginTransaction();

		session.persist(employee1);
		session.persist(address1);
		session.persist(address2);
		session.persist(address3);
		session.persist(address4);

		transaction.commit();
		
		
		Employee employee = session.find(Employee.class, 1);
		System.out.println(employee);
		System.out.println(employee.getAddress());
		
		
		Address add1 = session.find(Address.class, 1);
		Address add2 = session.find(Address.class, 2);
		Address add3 = session.find(Address.class, 3);
		Address add4 = session.find(Address.class, 4);
		
		System.out.println(add1);
		System.out.println(add1.getEmployee());
		
		System.out.println(add2);
		System.out.println(add2.getEmployee());
		
		System.out.println(add3);
		System.out.println(add3.getEmployee());
		
		System.out.println(add4);
		System.out.println(add4.getEmployee());

	}

}
