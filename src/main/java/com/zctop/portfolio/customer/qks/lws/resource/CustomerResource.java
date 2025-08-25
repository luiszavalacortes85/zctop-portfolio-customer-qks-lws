package com.zctop.portfolio.customer.qks.lws.resource;

import com.zctop.portfolio.customer.qks.lws.model.CustomerRequest;
import com.zctop.portfolio.customer.qks.lws.model.CustomerResponse;
import com.zctop.portfolio.customer.qks.lws.model.db.Customer;
import com.zctop.portfolio.customer.qks.lws.service.CustomerService;
import com.zctop.portfolio.customer.qks.lws.util.Constant;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@Path("/customers")
@ApplicationScoped
@RequiredArgsConstructor
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerResource {

    private final CustomerService customerService;

    @GET
    @Path("/get/")
    public CustomerResponse getAll() {
        List<Customer> products = customerService.getAll();
        if (products.isEmpty()) {
            return CustomerResponse.builder()
                    .code(1).description("Error")
                    .build();
        }
        return CustomerResponse.builder()
                .code(0).description("Success")
                .entity(products)
                .build();
    }

    @GET
    @Path("/get/by/{param}")
    public CustomerResponse getByPrice(@PathParam("param") String param, CustomerRequest customerRequest) {
        List<Customer> customers;
        if(Constant.PARAM_TYPE_RFC.equals(param)) {
            customers = customerService.getByRfc(customerRequest.getRfc());
        } else {
            customers = customerService.getByName(customerRequest.getName());
        }
        if (customers.isEmpty()) {
            return CustomerResponse.builder()
                    .code(1).description("Error")
                    .build();
        }
        return CustomerResponse.builder()
                .code(0).description("Success")
                .entity(customers)
                .build();
    }

    @GET
    @Path("/get/{id}")
    public CustomerResponse getOne(@PathParam("id") Long id) {
        var customer = customerService.getCustomer(id);
        return customerService.createResponse(customer);
    }

    @POST
    @Path("/add/")
    public CustomerResponse create(CustomerRequest customerRequest) {
        var product = customerService.addCustomer(customerRequest.getName(), customerRequest.getRfc(),
                                                  customerRequest.getEmail());
        return customerService.createResponse(product);
    }

    @PUT
    @Path("/update/")
    public CustomerResponse update(CustomerRequest customerRequest) {
        var product = customerService.updateCustomer(customerRequest.getId(), customerRequest.getName(),
                                                     customerRequest.getRfc(), customerRequest.getEmail());
        return customerService.createResponse(product);
    }

    @DELETE
    @Path("/delete/{id}")
    public CustomerResponse delete(@PathParam("id") Long id) {
        var customer = customerService.getCustomer(id);
        customerService.deleteCustomer(customer.id);
        customer.name = null;
        customer.rfc = null;
        customer.email = null;
        return customerService.createResponse(customer);
    }

}
