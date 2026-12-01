package com.company.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.company.entity.Product;
import com.company.util.HibernateUtil;

public class ProductDAO {

	public void save(Product product) {
		
		Session session = HibernateUtil.getfactory().openSession();
        Transaction tx = session.beginTransaction();
		
		session.persist(product);
		
		tx.commit();
		
		session.close();
	}
}
