package com.site.customer_service.service;

import com.site.customer_service.model.Customer;
import com.site.customer_service.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(String id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer with ID " + id + " is not found"));
    }

    public Customer createCustomer(Customer customer) {
        customer.setId(null);
        return customerRepository.save(customer);
    }

    public Customer updateCustomer(String id, Customer customer) {
        Customer currentCustomer = getCustomerById(id);
        currentCustomer.setFullName(customer.getFullName());
        currentCustomer.setEmail(customer.getEmail());
        currentCustomer.setPhone(customer.getPhone());
        return customerRepository.save(currentCustomer);
    }

    public void deleteCustomer(String id) {
        Customer currentCustomer = getCustomerById(id);
        customerRepository.delete(currentCustomer);
    }
}
