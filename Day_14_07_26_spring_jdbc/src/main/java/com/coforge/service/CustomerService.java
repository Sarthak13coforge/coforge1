package com.coforge.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dao.CustomerDao;
import com.coforge.entitire.Customer;

@Service
public class CustomerService {

	@Autowired
	CustomerDao dao;
	
	
	public List<Customer> getAllCustomers() {
		
		return dao.getAllCustomers();
	}
	
	public int addCustomer(Customer customer) {
		return dao.addCustomer(customer);
		
		
	}
	
	public Customer getCustomerById(long cid) {
		return dao.getCustomerById(cid);
	}
	
	public int updateCustomer(Customer customer) {
		return dao.updateCustomer(customer);
	}
	public int deleteCustomer(long cid) {
		
		return dao.deleteCustomer(cid);
		
	}

}
