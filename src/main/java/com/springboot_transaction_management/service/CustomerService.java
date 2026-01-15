package com.springboot_transaction_management.service;

import com.springboot_transaction_management.dto.CustomerDto;
import com.springboot_transaction_management.entity.Address;
import com.springboot_transaction_management.entity.Customer;
import com.springboot_transaction_management.repository.AddressRepository;
import com.springboot_transaction_management.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    AddressRepository addressRepository;

    // set Address address = new Address() for working
    @Transactional
    public String saveCustomer(CustomerDto customerDto) {
        Customer customer = new Customer();
        customer.setName(customerDto.getCustomerName());
        customer.setUrl(customerDto.getWebsite());
        Customer dbCustomer = customerRepository.save(customer);
        Address address = null;
        address.setArea(customerDto.getArea());
        address.setCity(customerDto.getCity());
        address.setCountry(customerDto.getCountry());
        address.setPinCode(customerDto.getPinCode());
        address.setCustomer(customer);
        Address dbAddress = addressRepository.save(address);

        return "Customer saved successfully: " + dbCustomer.getId();


    }

    public CustomerDto getAllCustomers(){
        return null;
    }
}
