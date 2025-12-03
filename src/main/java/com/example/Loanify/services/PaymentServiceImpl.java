package com.example.Loanify.services;

import com.example.Loanify.exceptions.CustomException;
import com.example.Loanify.models.dtos.PaymentRequestDTO;
import com.example.Loanify.models.dtos.PaymentResponseDTO;
import com.example.Loanify.models.dtos.ProofUploadResponseDTO;
import com.example.Loanify.models.entities.EmiPayment;
import com.example.Loanify.models.entities.EmiSchedule;
import com.example.Loanify.models.entities.PaymentProof;
import com.example.Loanify.models.enums.PaymentStatus;
import com.example.Loanify.repositories.EMIPaymentRepository;
import com.example.Loanify.repositories.EmiScheduleRepository;
import com.example.Loanify.repositories.PaymentProofRepository;
import com.example.Loanify.utils.generators.EMI_PaymentGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.UUID;

@Service
public class PaymentServiceImpl {

    @Autowired
    private EmiScheduleRepository emiScheduleRepository;

    @Autowired
    private EMIPaymentRepository paymentRepository;

    @Autowired
    private PaymentProofRepository paymentProofRepository;


    public PaymentResponseDTO recordPayment(PaymentRequestDTO dto) {


        EmiSchedule emi = emiScheduleRepository.findByEmiId(dto.getEmiId())
                .orElseThrow(() -> new CustomException("EMI not found", HttpStatus.NOT_FOUND));

        // Late payment logic
        LocalDateTime now = LocalDateTime.now();
        boolean isLate = now.isAfter(emi.getDueDate());

        // Create payment entry
        EmiPayment payment = EmiPayment.builder()
                .emiPaymentId(EMI_PaymentGenerator.generate())
                .emiSchedule(emi)
                .amount(dto.getAmount())
                .paymentMode(dto.getPaymentMode())
                .paymentStatus(PaymentStatus.COMPLETED)
                .paymentTimestamp(now)
                .isLate(isLate)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        paymentRepository.save(payment);

        return toDto(payment);
    }

    // UPLOAD PROOF FILE
    public ProofUploadResponseDTO uploadProof(String paymentId, MultipartFile file) {

        EmiPayment payment = paymentRepository.findByEmiPaymentId(paymentId)
                .orElseThrow(() -> new CustomException("Payment not found", HttpStatus.NOT_FOUND));

        try {
            String folder = "uploads/payments/";
            File dir = new File(folder);
            if (!dir.exists()) dir.mkdirs();

            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
            String filePath = folder + filename;

            file.transferTo(new File(filePath));

            PaymentProof proof = PaymentProof.builder()
                    .emiPayment(payment)
                    .filePath(filePath)
                    .fileName(file.getOriginalFilename())
                    .contentType(file.getContentType())
                    .fileSize(file.getSize())
                    .uploadedAt(OffsetDateTime.now().toLocalTime())
                    .build();

            paymentProofRepository.save(proof);

            return ProofUploadResponseDTO.builder()
                    .paymentId(paymentId)
                    .fileName(file.getOriginalFilename())
                    .message("Proof uploaded successfully")
                    .build();

        } catch (Exception e) {
            throw new CustomException("File upload error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    // mapper :
    private PaymentResponseDTO toDto(EmiPayment p) {
        return PaymentResponseDTO.builder()
                .paymentId(EMI_PaymentGenerator.generate())
                .emiId(p.getEmiSchedule().getEmiId())
                .amount(p.getAmount())
                .paymentMode(p.getPaymentMode())
                .paymentStatus(p.getPaymentStatus())
                .paymentTimestamp(p.getPaymentTimestamp())
                .isLate(p.getIsLate())
                .build();
    }

}
