package com.jfs.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.jfs.model.Customer;
import com.jfs.repository.CustomerRepository;

@Service("customerService")
@Scope("singleton")
public class CustomerServiceImpl implements CustomerService {
	//@Autowired byType
	private CustomerRepository customerRepository;
	
//	public CustomerServiceImpl() {
//		System.out.println("We are using default constructor injection!");
//	}
	@Autowired //constructor
	public CustomerServiceImpl(CustomerRepository customerRepository) {
		System.out.println("We are using constructor injection!");
		this.customerRepository = customerRepository;
	}
	//@Autowired //byName
	public void setCustomerRepository(CustomerRepository customerRepository) {
		System.out.println("Setter injection invoked");
		this.customerRepository = customerRepository;
	}
	
	@Override
	public ArrayList<Customer> findAll() {
		return customerRepository.findAll();
	}
}
