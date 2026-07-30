package com.finance.frauddetection.repository;

import com.finance.frauddetection.models.Customer;

import java.util.List;

public interface ICustomerRepository {
    List<Customer> findAll();

    Customer findById(int id);

    int save(Customer customer);

    boolean update(int id, Customer customer);

    boolean deleteById(int id);
}

