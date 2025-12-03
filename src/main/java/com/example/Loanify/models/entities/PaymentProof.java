package com.example.Loanify.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "payment_proof")
@Builder
public class PaymentProof {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "payment_id", nullable = false)
    private EmiPayment emiPayment;

    @Column(name = "file_path", nullable = false)
    private String filePath;

    @Column(name = "fileName")
    private String fileName;

    @Column(name = "contentType")
    private String contentType;

    @Column(name = "fileSize")
    private Long fileSize;

    @Column(name = "uploadedAt")
    private LocalTime uploadedAt;
}
