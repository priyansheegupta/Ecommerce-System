package com.company.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;


@Entity
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int customerId;
	private String name;
	private String email;
	private String phone;
	
	@OneToMany(mappedBy ="customer",cascade=CascadeType.ALL)
	private List<Order> order=new ArrayList<>();
	
	public Customer() {}
	
	public Customer(String name,String email,String phone) {
		this.name = name;
		this.email = email;
		this.phone = phone;	
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public List<Order> getOrder() {
		return order;
	}

	public void setOrder(List<Order> order) {
		this.order = order;
	}
	
	
	
}
