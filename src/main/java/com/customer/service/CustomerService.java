package com.customer.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.customer.entity.Customer;
import com.customer.repository.CustomerRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CustomerService {

	private final CustomerRepository repository;

	public CustomerService(CustomerRepository repository) {
		this.repository = repository;
	}

	public Customer addCustomer(Customer cust) {
		return repository.save(cust);

	}

	public List<Customer> getAllCustomers() {
		return repository.findAll();
	}

	public Customer getCustById(long id) {
		return repository.findById(id).get();
	}

	public void deleteCustomer(long custId) {

		Customer cust = getCustById(custId);
		repository.delete(cust);
		System.out.println("Deleted the Customer with ID: " + custId);
	}
	public Customer modifyCustomer(long custId, Customer custDetails) {
		Customer existingCust = getCustById(custId);
		existingCust.setCname(custDetails.getCname());
		existingCust.setAddress(custDetails.getAddress());
		return repository.save(existingCust);
	}
}
