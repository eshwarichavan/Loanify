package com.example.Loanify.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApproveLoanResponseDTO {

    private String loanId;
    private String status;
    private LocalDateTime approvedAt;
    private String message;
}