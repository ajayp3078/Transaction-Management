package com.springboot_transaction_management.controller;

import com.springboot_transaction_management.dto.CustomerDto;
import com.springboot_transaction_management.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping("/saveCustomer")
    public ResponseEntity<String> saveCustomer(@RequestBody CustomerDto customerDto){
        String result = customerService.saveCustomer(customerDto);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/getCustomers")
    public ResponseEntity<List<CustomerDto>> getAllCustomers(){
        return ResponseEntity.ok(null);
    }

}
