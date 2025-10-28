package com.demo.controller;

import com.demo.model.Address;
import com.demo.model.Customer;
import com.demo.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public List<Customer> findAllCustomers() {
        return customerService.findAll();
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer){
        return customerService.addCustomer(customer);
    }

    @PutMapping
    public Customer updateCustomer(@RequestBody Customer customer){
        return customerService.updateCustomer(customer);
    }
    @DeleteMapping
    public void deleteCustomer(@RequestBody Customer customer){
        customerService.deleteCustomer(customer);
    }

    @PostMapping("/{id}/address")
    public void addOrUpdateAddress(@PathVariable String id, @RequestBody Address address){
        customerService.addOrUpdateAddress(id, address);
    }


    @DeleteMapping("/{id}/address")
    public void deleteAddress(@PathVariable String id,@RequestParam String type, @RequestBody Address address){
        customerService.deleteAddress(id, type, address);
    }

    @GetMapping("/search")
    public Customer searchCustomer(@RequestBody Customer customer){
        return customerService.searchCustomerByIdPhoneEmail(customer);
    }


}
