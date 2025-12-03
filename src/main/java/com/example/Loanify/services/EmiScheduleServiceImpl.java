package com.example.Loanify.services;

import com.example.Loanify.exceptions.CustomException;
import com.example.Loanify.models.dtos.EMIResponseDTO;
import com.example.Loanify.models.entities.EmiSchedule;
import com.example.Loanify.models.entities.LoanApplication;
import com.example.Loanify.models.enums.EmiStatus;
import com.example.Loanify.models.enums.LoanApplicationStatus;
import com.example.Loanify.repositories.EmiScheduleRepository;
import com.example.Loanify.repositories.LoanRepository;
import com.example.Loanify.utils.generators.EMIGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class EmiScheduleServiceImpl {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private EmiScheduleRepository emiScheduleRepository;


    public String generateEmiSchedule(String loanId) {

        LoanApplication loan = loanRepository.findByApplicationId(loanId)
                .orElseThrow(() -> new CustomException("Loan not found", HttpStatus.NOT_FOUND));

        //  Only APPROVED loans can generate emi:
        if (loan.getStatus() != LoanApplicationStatus.APPROVED) {
            throw new CustomException("Only APPROVED loans can generate EMI schedule", HttpStatus.BAD_REQUEST);
        }

        // Calculate EMI
        BigDecimal principal = loan.getRequestedAmount();
        int months = loan.getTermsMonth();

        BigDecimal monthlyPrincipal = principal.divide(BigDecimal.valueOf(months), 2, RoundingMode.HALF_UP);

        BigDecimal flatInterest = BigDecimal.valueOf(500);

        for (int i = 1; i <= months; i++) {
            EmiSchedule emi = EmiSchedule.builder()
                    .emiId(EMIGenerator.generate())
                    .loanApplication(loan)
                    .installmentNumber(i)
                    .dueDate(LocalDateTime.now().plusMonths(i))
                    .principalDue(monthlyPrincipal)
                    .interestDue(flatInterest)
                    .feesDue(BigDecimal.ZERO)
                    .totalAmount(monthlyPrincipal.add(flatInterest))
                    .status(EmiStatus.PENDING)
                    .build();

            emiScheduleRepository.save(emi);
        }

        return "EMI Schedule generated successfully";
    }

    public List<EMIResponseDTO> getEmiByLoan(String loanId) {
        return emiScheduleRepository.findByLoanApplication_ApplicationId(loanId)
                .stream()
                .map(this::toDto)
                .toList();
    }


    private EMIResponseDTO toDto(EmiSchedule e) {
        return EMIResponseDTO.builder()
                .emiId(EMIGenerator.generate())
                .installmentNumber(e.getInstallmentNumber())
                .dueDate(e.getDueDate())
                .principalDue(e.getPrincipalDue())
                .interestDue(e.getInterestDue())
                .totalAmount(e.getTotalAmount())
                .status(e.getStatus())
                .build();
    }
}
