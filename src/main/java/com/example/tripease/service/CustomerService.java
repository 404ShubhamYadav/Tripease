package com.example.tripease.service;

import com.example.tripease.Enum.Gender;
import com.example.tripease.dto.request.CustomerRequest;
import com.example.tripease.dto.responce.CustomerResponse;
import com.example.tripease.exception.CustomerNotFoundException;
import com.example.tripease.model.Customer;
import com.example.tripease.repository.CustomerRepository;
import com.example.tripease.transformers.CustomerTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;
    public CustomerResponse addCustomer(CustomerRequest customerRequest) {
//        RequestDTO to Entity
        Customer customer=CustomerTransformer.customerRequestToCustomer(customerRequest);
//    Save the entity to DB
        Customer savedCustomer = customerRepository.save(customer);

//        Saved entity to response DTO
        return CustomerTransformer.customerToCustomerResponse(customer);
    }

    public CustomerResponse getCustomer(int customerId) {
        Optional<Customer> optionalCustomer= customerRepository.findById(customerId);
        if(optionalCustomer.isEmpty()){
            throw new CustomerNotFoundException("Invalid customer-id");
        }
        Customer savedCustomer = optionalCustomer.get();
        //        Saved entity to response DTO
        return CustomerTransformer.customerToCustomerResponse(savedCustomer);

    }

    public List<CustomerResponse> getAllByGenderAndAge(Gender gender, int age) {
        List<Customer> customers = customerRepository.findByGenderAndAge(gender, age);
        List<CustomerResponse> customerResponses = new ArrayList<>();
        for (Customer customer:customers) {
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));
        }
        return customerResponses;
    }

    public List<CustomerResponse> getAllCustomerByGender( Gender gender) {
        List<Customer> customers =  customerRepository.getByGender(gender);
//        Entity -->ResponseDTO
        List<CustomerResponse> customerResponses = new ArrayList<>();
        for (Customer customer:customers) {
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));
        }
        return customerResponses;
    }

    public List<CustomerResponse> getByGenderAgeGreaterThan(Gender gender, int age) {
        List<Customer> customers = customerRepository.getByGenderAgeGreaterThan(gender, age);
        List<CustomerResponse> customerResponses = new ArrayList<>();
        for (Customer customer:customers) {
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));
        }
        return customerResponses;
    }
}
