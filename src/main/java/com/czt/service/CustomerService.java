/**
 * 
 */
package com.czt.service;

/**
 * 
 */
import org.springframework.stereotype.Service;

import com.czt.bean.Customer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CustomerService {
	
	private static final List<Customer> customers = new ArrayList<>();
    private static final AtomicLong counter = new AtomicLong();

	// Initialize with some dummy data
    static {
        customers.add(new Customer(counter.incrementAndGet(), "Alice"));
        customers.add(new Customer(counter.incrementAndGet(), "Bob"));
    }
 
    public List<Customer> findAll() {
        return customers;
    }
 
    public Optional<Customer> findById(Long id) {
        return customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .findFirst();
    }
 
    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            customer.setId(counter.incrementAndGet());
        }
        customers.add(customer);
        return customer;
    }
    // Method to save an array/list of customers
    public List<Customer> saveAll(List<Customer> newCustomers) {
        for (Customer customer : newCustomers) {
            save(customer);
        }
        return newCustomers;
    }
 
    public void deleteById(Long id) {
        customers.removeIf(customer -> customer.getId().equals(id));
    }

}
