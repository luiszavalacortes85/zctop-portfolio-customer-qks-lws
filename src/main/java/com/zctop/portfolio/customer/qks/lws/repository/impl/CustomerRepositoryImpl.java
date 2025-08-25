package com.zctop.portfolio.customer.qks.lws.repository.impl;

import com.zctop.portfolio.customer.qks.lws.exception.CustomerException;
import com.zctop.portfolio.customer.qks.lws.model.db.Customer;
import com.zctop.portfolio.customer.qks.lws.repository.CustomerRepository;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@ApplicationScoped
@RequiredArgsConstructor
public class CustomerRepositoryImpl implements CustomerRepository {

    @Override
    public Customer addCustomer(String name, String rfc, String email) {
        var customer = new Customer(name, rfc, email);
        customer.persist();
        return customer;
    }

    @Override
    public Customer getCustomer(Long id) {
        return Customer.findById(id);
    }

    @Override
    public Customer updateCustomer(Long id, String name, String rfc, String email) {
        Customer customer = Customer.findById(id);
        if(customer == null) {
            throw new CustomerException("Customer not found", 404);
        }
        customer.name = name;
        customer.rfc = rfc;
        customer.email = email;
        customer.persistAndFlush();
        return customer;
    }

    @Override
    public void deleteCustomer(Long id) {
        Customer customer = Customer.findById(id);
        if(customer == null) {
            throw new CustomerException("Customer not found", 404);
        }
        customer.delete();
    }

    @Override
    public List<Customer> getAll() {
        return Customer.listAll();
    }

    @Override
    public List<Customer> getByRfc(String rfc) {
        return Customer.list("rfc", rfc);
    }

    @Override
    public List<Customer> getByName(String name) {
        return Customer.list("name", name);
    }
}
