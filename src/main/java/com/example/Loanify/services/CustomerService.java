package com.example.Loanify.services;

import com.example.Loanify.models.dtos.CustomerCreateRequestDTO;
import com.example.Loanify.models.dtos.CustomerResponseDTO;

public interface CustomerService {

    CustomerResponseDTO createCustomer(CustomerCreateRequestDTO request);
    CustomerResponseDTO getCustomer(Long id);
}
