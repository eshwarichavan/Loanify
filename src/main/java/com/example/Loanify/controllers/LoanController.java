package com.example.Loanify.controllers;

import com.example.Loanify.models.dtos.LoanCreateRequestDTO;
import com.example.Loanify.models.dtos.LoanUpdateStatusDTO;
import com.example.Loanify.services.LoanServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loanApplication")
@Tag(name="Loan Application API",description = "This is loan application controller API to manage all the operations of loan application.")
public class LoanController {

    @Autowired
    private LoanServiceImpl loanService;


    //create loan :
    @PostMapping
    @Operation(summary = "Create a new loan application")
    public ResponseEntity<?> create(@Valid @RequestBody LoanCreateRequestDTO dto) {
        return ResponseEntity.ok(loanService.createLoan(dto));
    }


    // get by loanId :
    @GetMapping("/{loanId}")
    @Operation(summary = "Get loan by loanId")
    public ResponseEntity<?> getById(@PathVariable String loanId) {
        return ResponseEntity.ok(loanService.getLoanById(loanId));
    }


    // get all loans for a customer :
    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Get all loans for a customer")
    public ResponseEntity<?> getLoansByCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(loanService.getLoansByCustomerId(customerId));
    }


    // update status :
    @PutMapping("/{loanId}/status")
    @Operation(summary = "Update loan application status")
    public ResponseEntity<?> updateStatus(
            @PathVariable String loanId,
            @Valid @RequestBody LoanUpdateStatusDTO dto) {

        return ResponseEntity.ok(loanService.updateLoanStatus(loanId, dto));
    }
}


