package com.customer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.customer.entity.Customer;
import com.customer.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	private final CustomerService custservice;

	public CustomerController(CustomerService custservice) {
		super();
		this.custservice = custservice;
	}

	@PostMapping
	public ResponseEntity<Customer> addCustomer(@RequestBody Customer cust) {
		Customer savedCustomer = custservice.addCustomer(cust);
		return new ResponseEntity<Customer>(savedCustomer, HttpStatus.CREATED);

	}

	@PutMapping("/{id}")
	public ResponseEntity<Customer> updateCustomer(@PathVariable long id, @RequestBody Customer custDetails) {

		Customer updatedCustomer = custservice.modifyCustomer(id, custDetails);
		return ResponseEntity.ok(updatedCustomer);
	}
	@GetMapping
	public ResponseEntity<List<Customer>> getAllCustomers(){
		
		List<Customer> customers = custservice.getAllCustomers();
		return ResponseEntity.ok(customers);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable long id){
		
		custservice.deleteCustomer(id);
		return ResponseEntity.ok("Customer deleted successfully with ID:"+id);		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Customer> getCustomerById(@PathVariable long id){
		Customer cust = custservice.getCustById(id);
		return ResponseEntity.ok(cust);
	}
}
