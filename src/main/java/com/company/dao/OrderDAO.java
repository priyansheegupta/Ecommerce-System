package com.company.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.company.entity.Order;
import com.company.util.HibernateUtil;

public class OrderDAO {

	public void saveOrder(Order order) {
Session session = HibernateUtil.getfactory().openSession();
		
		Transaction tx = session.beginTransaction();
		
		session.persist(order);
		
		tx.commit();
		
		session.close();
	}
	
	public Order getOrder(int id) {
		Session session = HibernateUtil.getfactory().openSession();
		
	
		 Order order = session.get(Order.class, id);

        session.close();

        return order;
	}
}
