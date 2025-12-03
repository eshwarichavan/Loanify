package com.example.Loanify.models.entities;

import com.example.Loanify.models.enums.LoanApplicationStatus;
import com.example.Loanify.models.enums.ProductCode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="loan_application")
@Data
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "application_id", unique = true, nullable = false)
    private String applicationId;

    @Column(name = "requested_amount", nullable = false)
    private BigDecimal requestedAmount;

    @Column(name = "approved_amount")
    private BigDecimal approvedAmount;

    @Column(name = "terms_month")
    private Integer termsMonth;

    @Column(name = "interest_rate_percent")
    private BigDecimal interestRatePercent;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "updated_by")
    private Long updatedBy;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;



    // injecting enums :
    @Enumerated(EnumType.STRING)
    @Column(name = "product_code")
    private ProductCode productCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "loan_application_status", nullable = false)
    private LoanApplicationStatus status = LoanApplicationStatus.DRAFT;


    // mappings :
    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private List<EmiSchedule> emiSchedules;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;


}
