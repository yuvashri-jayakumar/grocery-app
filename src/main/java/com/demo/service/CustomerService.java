package com.demo.service;

import com.demo.model.Address;
import com.demo.model.Customer;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CustomerService {

    List<Customer> findAll();

    Customer addCustomer(Customer customer);
    Customer updateCustomer(Customer customer);
    void deleteCustomer(Customer customer);



    void deleteAddress(String id,String type, Address address);

    void addOrUpdateAddress(String id, Address address);


    Customer searchCustomerByIdPhoneEmail(Customer customer);
}
