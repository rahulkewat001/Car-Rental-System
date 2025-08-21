package com.rahul.carrental.service;

import com.rahul.carrental.entity.Customer;
import com.rahul.carrental.repository.customerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private customerRepository customerRepository;

    public CustomerServiceImpl(customerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }


    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
}
