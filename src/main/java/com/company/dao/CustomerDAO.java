package com.company.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.company.entity.Customer;
import com.company.util.HibernateUtil;


public class CustomerDAO {

	public void save(Customer customer) {
		Session session = HibernateUtil.getfactory().openSession();
		
		Transaction tx = session.beginTransaction();
		
		session.persist(customer);
		
		tx.commit();
		
		session.close();
	}
	
	public Customer getById(int id) {
		Session session = HibernateUtil.getfactory().openSession();
		
		 Customer customer = session.get(Customer.class, id);

	        session.close();

	        return customer;
	}
}
