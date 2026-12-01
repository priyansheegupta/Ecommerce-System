package com.company.service;

import com.company.dao.ProductDAO;
import com.company.entity.Product;

public class ProductService {

	ProductDAO dao = new ProductDAO();
	
	public void addProduct(Product product) {
		
		dao.save(product);
	}
}
