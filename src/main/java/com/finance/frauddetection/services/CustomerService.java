package com.finance.frauddetection.services;

import com.finance.frauddetection.models.Customer;
import com.finance.frauddetection.repository.ICustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final ICustomerRepository customerRepository;

    public CustomerService(ICustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(int id) {
        return customerRepository.findById(id);
    }

    public Customer createCustomer(Customer customer) {
        int generatedId = customerRepository.save(customer);
        customer.setId(generatedId);
        return customer;
    }

    public Customer updateCustomer(int id, Customer customer) {
        boolean updated = customerRepository.update(id, customer);
        if (!updated) {
            return null;
        }
        customer.setId(id);
        return customer;
    }

    public boolean deleteCustomer(int id) {
        return customerRepository.deleteById(id);
    }
}

