package com.jfs.repository;

import java.util.ArrayList;
import java.util.List;

import com.jfs.model.Customer;

public interface CustomerRepository {

	ArrayList<Customer> findAll();

}