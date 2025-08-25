package com.zctop.portfolio.customer.qks.lws.service;

import com.zctop.portfolio.customer.qks.lws.model.CustomerResponse;
import com.zctop.portfolio.customer.qks.lws.model.db.Customer;

import java.util.List;

public interface CustomerService {

    Customer addCustomer(String name, String rfc, String email);

    Customer getCustomer(Long id);

    Customer updateCustomer(Long id, String name, String rfc, String email);

    void deleteCustomer(Long id);

    List<Customer> getAll();

    List<Customer> getByRfc(String rfc);

    List<Customer> getByName(String name);

    CustomerResponse createResponse(Customer product);

}
