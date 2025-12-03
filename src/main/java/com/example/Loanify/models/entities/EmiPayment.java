package com.example.Loanify.models.entities;

import com.example.Loanify.models.enums.PaymentMode;
import com.example.Loanify.models.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Table(name="emi_payment")
public class EmiPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "emi_payment_id", nullable = false)
    private String emiPaymentId;

    // mappings :
    @ManyToOne
    @JoinColumn(name = "emi_id", nullable = false)
    private EmiSchedule emiSchedule;

    @Column(name="amount", nullable = false)
    private BigDecimal amount;

    //enum injected :
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method")
    private PaymentMode paymentMode;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    @Column(name = "paymentTimestamp")
    private LocalDateTime paymentTimestamp ;

    @Column(name = "isLate")
    private Boolean isLate;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    //mappings :
    @OneToMany(mappedBy = "emiPayment", cascade = CascadeType.ALL)
    private List<PaymentProof> proofs;
}
