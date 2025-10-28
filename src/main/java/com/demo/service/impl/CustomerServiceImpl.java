package com.demo.service.impl;

import com.demo.model.Address;
import com.demo.model.Customer;
import com.demo.repo.CustomerRepository;
import com.demo.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    public Customer addCustomer(Customer customer) {
        return (Customer) customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        return  (Customer) customerRepository.save(customer);
    }

    @Override
    public void deleteCustomer(Customer customer) {
            customerRepository.delete(customer);
    }

    @Override
    public void deleteAddress(String customerId, String type, Address address) {
        customerRepository.deleteAddress(customerId,type, address);
    }

    @Override
    public void addOrUpdateAddress(String id, Address address) {
        if(customerRepository.addressExistsByType(id, address.getType())) {
            //update the customer address
            customerRepository.updateAddress(id, address.getType(), address);
        } else {
            customerRepository.addAddress(id, address);
        }
    }

    @Override
    public Customer searchCustomerByIdPhoneEmail(Customer customer) {
       return customerRepository.findByIdPhoneEmail(customer.getId(),customer.getPhone(),customer.getEmail());
    }
}
