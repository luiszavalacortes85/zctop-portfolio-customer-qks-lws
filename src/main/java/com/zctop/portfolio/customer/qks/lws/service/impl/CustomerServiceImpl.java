package com.zctop.portfolio.customer.qks.lws.service.impl;

import com.zctop.portfolio.customer.qks.lws.model.CustomerResponse;
import com.zctop.portfolio.customer.qks.lws.model.db.Customer;
import com.zctop.portfolio.customer.qks.lws.repository.CustomerRepository;
import com.zctop.portfolio.customer.qks.lws.service.CustomerService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@ApplicationScoped
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    @Transactional(rollbackOn = Exception.class)
    public Customer addCustomer(String name, String rfc, String email) {
        log.info("Add customer [{}] with rfc [{}] and email [{}]", name, rfc, email);
        return customerRepository.addCustomer(name, rfc, email);
    }

    @Override
    @Transactional
    public Customer getCustomer(Long id) {
        log.info("Get customer by id [{}]", id);
        return Customer.findById(id);
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public Customer updateCustomer(Long id, String name, String rfc, String email) {
        log.info("Update customer [{}] with id [{}]", name, id);
        return customerRepository.updateCustomer(id, name, rfc, email);
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public void deleteCustomer(Long id) {
        log.info("Delete customer by id [{}]", id);
        customerRepository.deleteCustomer(id);
    }

    @Override
    @Transactional
    public List<Customer> getAll() {
        log.info("Get all products");
        return customerRepository.getAll();
    }

    @Override
    @Transactional
    public List<Customer> getByRfc(String rfc) {
        log.info("Get customer by rfc [{}]", rfc);
        return customerRepository.getByRfc(rfc);
    }

    @Override
    @Transactional
    public List<Customer> getByName(String name) {
        log.info("Get customer by name [{}]", name);
        return customerRepository.getByName(name);
    }

    @Override
    public CustomerResponse createResponse(Customer customer) {
        if (customer == null) {
            return CustomerResponse.builder()
                    .code(1).description("Error")
                    .build();
        }
        List<Customer> customers = new ArrayList<>();
        customers.add(customer);
        return CustomerResponse.builder()
                .code(0).description("Success")
                .entity(customers)
                .build();
    }
}
