package com.company.service;

import com.company.dao.OrderDAO;
import com.company.entity.Order;

public class OrderService {

	OrderDAO dao = new OrderDAO();
	
	public void placeOrder(Order order) {
		
		dao.saveOrder(order);
	}
}
