/**
 * 
 */
package com.czt.rest;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.czt.bean.Customer;
import com.czt.service.CustomerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 
 */
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	/*
	 * @RequestMapping(path = "/customer", method = RequestMethod.GET) public
	 * Customer getCustomer() {
	 * 
	 * Customer c1 = new Customer(); c1.setCustomerId((long) 101);
	 * c1.setCustomerName("Anita"); c1.setCustomerAddress("NEW DELHI"); return c1; }
	 */

	@Autowired
	private CustomerService customerService;

	// READ: Get all customers (returns a JSON array)
	@GetMapping
	public List<Customer> getAllCustomers() {
		return customerService.findAll();
	}

	// CREATE: Add a single customer
	@PostMapping("/single")
	public Customer addCustomer(@RequestBody Customer customer) {
		return customerService.save(customer);
	}

	// CREATE: Add an array/list of customers
	@PostMapping("/batch")
	public List<Customer> addCustomers(@RequestBody List<Customer> customers) {
		// Spring automatically converts the incoming JSON array to a List<Customer>
		return customerService.saveAll(customers);
	}

	// READ: Get a customer by ID
	@GetMapping("/{id}")
	public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
		return customerService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// DELETE: Delete a customer by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
		customerService.deleteById(id);
		return ResponseEntity.noContent().build();
	}

}
