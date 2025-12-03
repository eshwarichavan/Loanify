package com.example.Loanify.services;

import com.example.Loanify.exceptions.CustomException;
import com.example.Loanify.models.dtos.CustomerCreateRequestDTO;
import com.example.Loanify.models.dtos.CustomerResponseDTO;
import com.example.Loanify.models.dtos.CustomerUpdateRequestDTO;
import com.example.Loanify.models.entities.Customer;
import com.example.Loanify.repositories.CustomerRepository;
import com.example.Loanify.utils.generators.CustomerIdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerServiceImpl {

    @Autowired
    private CustomerRepository customerRepository;

    // create customer :
    public CustomerResponseDTO createCustomer(CustomerCreateRequestDTO dto){
        if(dto.getAge() < 18){
            throw new CustomException("Customer Must be 18+ years old", HttpStatus.BAD_REQUEST);
        }

        Customer customer=Customer.builder()
                .customerId(CustomerIdGenerator.generate())
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .age(dto.getAge())
                .gender(dto.getGender())
                .city(dto.getCity())
                .country(dto.getCountry() != null ? dto.getCountry() : "India")
                .isActive(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        customerRepository.save(customer);
        return mapToResponse(customer);
    }


    // get customer by id :
    public CustomerResponseDTO getCustomerById(String customerId){

        Customer customer=customerRepository.findByCustomerId(customerId)
                .orElseThrow(()->
                        new CustomException("Customer not found",HttpStatus.NOT_FOUND));

        return mapToResponse(customer);
    }


    // get all customer :
    public List<CustomerResponseDTO> getAllCustomer(){

        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // update by id :
    public CustomerResponseDTO updateCustomer(String customerId, CustomerUpdateRequestDTO dto) {

        Customer customer = customerRepository.findByCustomerId(customerId)
                .orElseThrow(() ->
                        new CustomException("Customer not found", HttpStatus.NOT_FOUND));


        if(dto.getName() != null) customer.setName(dto.getName());
        if(dto.getEmail() != null) customer.setEmail(dto.getEmail());
        if(dto.getGender() != null) customer.setGender(dto.getGender());
        if(dto.getCity() != null) customer.setCity(dto.getCity());
        if(dto.getAge() != null)
        {
            if(dto.getAge() < 18)
                throw new CustomException("Age must be 18+", HttpStatus.BAD_REQUEST);
            customer.setAge(dto.getAge());
        }

        if(dto.getIsActive() != null) customer.setIsActive(dto.getIsActive());

        customerRepository.save(customer);

        return mapToResponse(customer);
    }


    // delete :
    public void deleteCustomer(String customerId) {
        Customer customer = customerRepository.findByCustomerId(customerId)
                .orElseThrow(() ->
                        new CustomException("Customer not found", HttpStatus.NOT_FOUND));

        // Soft delete instead of hard delete
        customer.setIsActive(false);
        customerRepository.save(customer);
    }


    // mapper :
    private CustomerResponseDTO mapToResponse(Customer customer){
        return CustomerResponseDTO.builder()
                .id(customer.getId())
                .userId(customer.getCustomerId())
                .name(customer.getName())
                .email(customer.getEmail())
                .age(customer.getAge())
                .isActive(customer.getIsActive())
                .build();
    }
}
