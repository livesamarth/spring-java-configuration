package com.jfs.repository;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.jfs.model.Customer;

@Repository("customerRepository")
public class CustomerRepositoryImpl implements CustomerRepository 
{
	@Override
	public ArrayList<Customer> findAll()
	{ 
		ArrayList<Customer> customers = new ArrayList<Customer>();
		Customer c = new Customer();
		c.setFirstName("Sam");
		c.setLastName("Gupta");
		customers.add(c);
		return customers;
	}
}
 