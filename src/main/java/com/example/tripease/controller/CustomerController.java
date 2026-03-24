package com.example.tripease.controller;

import com.example.tripease.Enum.Gender;
import com.example.tripease.dto.request.CustomerRequest;
import com.example.tripease.dto.responce.CustomerResponse;
import com.example.tripease.model.Customer;
import com.example.tripease.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping("/add")
    public CustomerResponse addCustomer(@RequestBody CustomerRequest customerRequest){
        return customerService.addCustomer(customerRequest);
    }

    @GetMapping("/get/customer-id/{id}")
    public CustomerResponse getCustomer(@PathVariable("id") int customerId){
        return customerService.getCustomer(customerId);
    }

    @GetMapping("/getByGenderAndAge")
    public List<CustomerResponse> getAllByGenderAndAge(@RequestParam("gender") Gender gender,
                                                       @RequestParam("age") int age){
        return customerService.getAllByGenderAndAge(gender, age) ;
    }

    @GetMapping("/getAllByGender/{gender}")
    public List<CustomerResponse> getALlCustomerByGender(@PathVariable("gender") Gender gender){
        return customerService.getAllCustomerByGender(gender);
    }

    @GetMapping("/getByGenderAgeGreater-than")
    public List<CustomerResponse> getByGenderAgeGreaterThan(@RequestParam("gender") Gender gender,
                                                       @RequestParam("age") int age){
        return customerService.getByGenderAgeGreaterThan(gender, age) ;
    }


}
