package com.example.Loanify.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProofUploadResponseDTO {

    private String paymentId;
    private String fileName;
    private String message;
}
