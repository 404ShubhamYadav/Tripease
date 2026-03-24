package com.example.tripease.transformers;

import com.example.tripease.dto.request.CustomerRequest;
import com.example.tripease.dto.responce.CustomerResponse;
import com.example.tripease.model.Customer;

public class CustomerTransformer {

    public static Customer customerRequestToCustomer(CustomerRequest customerRequest){
            return Customer.builder()
                    .name(customerRequest.getName())
                    .emailId(customerRequest.getEmailId())
                    .age(customerRequest.getAge())
                    .gender(customerRequest.getGender())
                    .build();
    }

    public static CustomerResponse customerToCustomerResponse(Customer customer){
//        CustomerResponse customerResponse = new CustomerResponse();
//        customerResponse.setName(customer.getName());
//        customerResponse.setEmailId(customer.getEmailId());
//        customerResponse.setAge(customer.getAge());
//        return customerResponse;
        return CustomerResponse.builder()
                .name(customer.getName())
                .emailId(customer.getEmailId())
                .age(customer.getAge())
                .build();
    }
}
