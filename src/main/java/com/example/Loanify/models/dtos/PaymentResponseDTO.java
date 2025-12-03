package com.example.Loanify.models.dtos;

import com.example.Loanify.models.enums.PaymentMode;
import com.example.Loanify.models.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentResponseDTO {

    private String paymentId;
    private String emiId;

    private BigDecimal amount;
    private PaymentMode paymentMode;
    private PaymentStatus paymentStatus;

    private LocalDateTime paymentTimestamp;
    private Boolean isLate;
}
