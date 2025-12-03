package com.example.Loanify.services;

import com.example.Loanify.exceptions.CustomException;
import com.example.Loanify.models.dtos.ApproveLoanResponseDTO;
import com.example.Loanify.models.dtos.LoanCreateRequestDTO;
import com.example.Loanify.models.dtos.LoanResponseDTO;
import com.example.Loanify.models.dtos.LoanUpdateStatusDTO;
import com.example.Loanify.models.entities.Customer;
import com.example.Loanify.models.entities.LoanApplication;
import com.example.Loanify.models.enums.LoanApplicationStatus;
import com.example.Loanify.repositories.CustomerRepository;
import com.example.Loanify.repositories.EmiScheduleRepository;
import com.example.Loanify.repositories.LoanRepository;
import com.example.Loanify.utils.generators.LoanGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class LoanServiceImpl {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private EmiScheduleRepository emiScheduleRepository;

    @Autowired
    private EmiGenerationServiceImpl emiGenerationService;

    //create loan :
    public LoanResponseDTO createLoan(LoanCreateRequestDTO dto) {

        // check if customer exists
        Customer customer = customerRepository.findByCustomerId(dto.getCustomerId())
                .orElseThrow(() -> new CustomException("Customer not found", HttpStatus.NOT_FOUND));

        if (!customer.getIsActive()) {
            throw new CustomException("Inactive customer cannot apply for loan", HttpStatus.BAD_REQUEST);
        }

        LoanApplication loan = LoanApplication.builder()
                .applicationId(LoanGenerator.generate())
                .customer(customer)
                .productCode(dto.getProductCode())
                .requestedAmount(dto.getRequestedAmount())
                .termsMonth(dto.getTermsMonth())
                .interestRatePercent(dto.getInterestRatePercent())
                .status(LoanApplicationStatus.DRAFT)
                .build();

        loanRepository.save(loan);

        return mapToResponse(loan);
    }



    // get loan by id :
    public LoanResponseDTO getLoanById(String loanId) {
        LoanApplication loan = loanRepository.findByApplicationId(loanId)
                .orElseThrow(() -> new CustomException("Loan not found", HttpStatus.NOT_FOUND));

        return mapToResponse(loan);
    }


    // get loan by customer id :
    public List<LoanResponseDTO> getLoansByCustomerId(String customerId) {
        return loanRepository.findByCustomer_CustomerId(customerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    //update loan status :
    public LoanResponseDTO updateLoanStatus(String loanId, LoanUpdateStatusDTO dto) {

        LoanApplication loan = loanRepository.findByApplicationId(loanId)
                .orElseThrow(() -> new CustomException("Loan not found", HttpStatus.NOT_FOUND));

        // update status
        loan.setStatus(dto.getStatus());
        loan.setUpdatedAt(LocalDateTime.now());

        loanRepository.save(loan);

        return mapToResponse(loan);
    }


    // for approve loan :
    public ApproveLoanResponseDTO approveLoan(String loanId) {

        LoanApplication loan = loanRepository.findByApplicationId(loanId)
                .orElseThrow(() -> new CustomException("Loan not found", HttpStatus.NOT_FOUND));

        Customer customer = loan.getCustomer();
        if (customer == null) {
            throw new CustomException("Loan has no associated customer", HttpStatus.BAD_REQUEST);
        }

        if (!Boolean.TRUE.equals(customer.getIsActive())) {
            throw new CustomException("Associated customer is inactive", HttpStatus.BAD_REQUEST);
        }

        // statuses that block approval
        if (loan.getStatus() == LoanApplicationStatus.APPROVED) {
            throw new CustomException("Loan already approved", HttpStatus.BAD_REQUEST);
        }
        if (loan.getStatus() == LoanApplicationStatus.REJECTED
                || loan.getStatus() == LoanApplicationStatus.WITHDRAWN) {
            throw new CustomException("Loan cannot be approved (rejected or withdrawn)", HttpStatus.BAD_REQUEST);
        }
        if (loan.getStatus() != LoanApplicationStatus.SUBMITTED) {
            throw new CustomException("Loan must be in SUBMITTED status to be approved", HttpStatus.BAD_REQUEST);
        }

        // business value constraints
        if (loan.getTermsMonth() == null || loan.getTermsMonth() < 6) {
            throw new CustomException("Tenure must be at least 6 months", HttpStatus.BAD_REQUEST);
        }
        if (loan.getInterestRatePercent() == null
                || loan.getInterestRatePercent().compareTo(BigDecimal.valueOf(1)) < 0) {
            throw new CustomException("Interest rate must be at least 1%", HttpStatus.BAD_REQUEST);
        }
        if (loan.getRequestedAmount() == null || loan.getRequestedAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new CustomException("Invalid loan amount", HttpStatus.BAD_REQUEST);
        }

        // Now approve
        LocalDateTime approvedAt = LocalDateTime.now();
        loan.setStatus(LoanApplicationStatus.APPROVED);
        loan.setApprovedAmount(loan.getRequestedAmount());
        loan.setApprovedAt(approvedAt);
        loan.setUpdatedAt(LocalDateTime.now());
        loanRepository.save(loan);

        // Generate EMI schedule
        emiGenerationService.generateForApprovedLoan(loan, approvedAt);

        return ApproveLoanResponseDTO.builder()
                .loanId(loan.getApplicationId())
                .status(loan.getStatus().name())
                .approvedAt(approvedAt)
                .message("Loan approved and EMI schedule generated")
                .build();
    }


    // mapper :
    private LoanResponseDTO mapToResponse(LoanApplication loan) {
        return LoanResponseDTO.builder()
                .applicationId(LoanGenerator.generate())
                .customerId(loan.getCustomer().getCustomerId())
                .productCode(loan.getProductCode())
                .requestedAmount(loan.getRequestedAmount())
                .approvedAmount(loan.getApprovedAmount())
                .status(loan.getStatus())
                .build();
    }
}
