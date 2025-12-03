package com.example.Loanify.models.dtos;

import com.example.Loanify.models.enums.ProductCode;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanCreateRequestDTO {

    @NotBlank(message = "customer id is required")
    private String customerId;

    @NotNull
    private ProductCode productCode;

    @NotNull
    @DecimalMin("1.0")
    private BigDecimal requestedAmount;

    @NotNull
    @Min(1)
    private Integer termsMonth;

    @NotNull
    @DecimalMin("0.1")
    private BigDecimal interestRatePercent;
}
