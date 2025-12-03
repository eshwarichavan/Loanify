package com.example.Loanify.models.dtos;

import com.example.Loanify.models.enums.LoanApplicationStatus;
import com.example.Loanify.models.enums.ProductCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanResponseDTO {

    private String applicationId;
    private String customerId;
    private ProductCode productCode;
    private BigDecimal requestedAmount;
    private BigDecimal approvedAmount;
    private LoanApplicationStatus status;
}
