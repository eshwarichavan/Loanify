package com.example.Loanify.models.dtos;

import com.example.Loanify.Validators.StrictEmailAddress;
import com.example.Loanify.models.enums.PaymentMode;
import jakarta.validation.constraints.DecimalMin;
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
public class PaymentRequestDTO {

    @NotBlank
    private String emiId;

    @NotNull
    @DecimalMin("1.0")
    private BigDecimal amount;

    @NotNull
    private PaymentMode paymentMode;

}
