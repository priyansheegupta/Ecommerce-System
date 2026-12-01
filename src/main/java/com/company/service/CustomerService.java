package com.company.service;

import com.company.dao.CustomerDAO;
import com.company.entity.Customer;

public class CustomerService {

	CustomerDAO dao = new CustomerDAO();
	
	public void registerCustomer(Customer customer ) {
		dao.save(customer);
	}
	
	
}
