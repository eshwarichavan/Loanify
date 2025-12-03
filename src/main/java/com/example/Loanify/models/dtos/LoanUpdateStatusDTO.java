package com.example.Loanify.models.dtos;

import com.example.Loanify.models.enums.LoanApplicationStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanUpdateStatusDTO {

    @NotNull
    private LoanApplicationStatus status;
}
