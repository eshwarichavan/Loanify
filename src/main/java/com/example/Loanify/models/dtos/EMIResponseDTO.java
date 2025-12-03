package com.example.Loanify.models.dtos;

import com.example.Loanify.models.enums.EmiStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Data
@Builder
public class EMIResponseDTO {

    private String emiId;
    private Integer installmentNumber;
    private LocalDateTime dueDate;
    private BigDecimal principalDue;
    private BigDecimal interestDue;
    private BigDecimal totalAmount;
    private EmiStatus status;
}
