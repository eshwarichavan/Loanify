package com.example.Loanify.controllers;

import com.example.Loanify.models.dtos.CustomerCreateRequestDTO;
import com.example.Loanify.models.dtos.CustomerUpdateRequestDTO;
import com.example.Loanify.services.CustomerServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
@Tag(name = "Customer API", description ="This is Customer controller API to manage all the operations of customer.")  //for swagger
public class CustomerController {

    @Autowired
    private CustomerServiceImpl customerService;


    // create :
    @PostMapping
    @Operation(summary = "Create Customer")
    public ResponseEntity<?> create(
            @Valid
            @RequestBody CustomerCreateRequestDTO request) {
        return ResponseEntity.ok(customerService.createCustomer(request));
    }


    // get by id :
    @GetMapping("/{customerId}")
    @Operation(summary = "get customer by id")
    public ResponseEntity<?> getById(@PathVariable String customerId) {
        return ResponseEntity.ok(customerService.getCustomerById(customerId));
    }


    // get all customer :
    @GetMapping
    @Operation(summary = "get all customer")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok(customerService.getAllCustomer());
    }

    // update :
    @PutMapping("/{customerId}")
    @Operation(summary = "Update Customer")
    public ResponseEntity<?> update(
            @PathVariable String customerId,
            @Valid
            @RequestBody CustomerUpdateRequestDTO request) {

        return ResponseEntity.ok(customerService.updateCustomer(customerId, request));
    }


    // delete :
    @DeleteMapping("/{customerId}")
    @Operation(summary = "delete customer by id")
    public String deleteById(@PathVariable String customerId) {
        customerService.deleteCustomer(customerId);
        return "Customer deleted successfully";
    }
}
