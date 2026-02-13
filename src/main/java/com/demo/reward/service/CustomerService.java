package com.demo.reward.service;

import java.util.List;

import com.demo.reward.dto.CustomerRequest;
import com.demo.reward.entity.Customer;

public interface CustomerService {
	
	public Customer createCustomer(CustomerRequest request);
	
	public Customer getCustomer(Long id);
	
	public List<Customer> getAllCustomer(); 

}
