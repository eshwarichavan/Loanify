package com.example.Loanify.controllers;

import com.example.Loanify.models.dtos.PaymentRequestDTO;
import com.example.Loanify.services.PaymentServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Tag(name = "Payment API", description = "Handles EMI Payments & Proof Uploads")
public class PaymentController {

    @Autowired
    private PaymentServiceImpl paymentService;

    // record emi payment :
    @PostMapping
    @Operation(summary = "Record EMI Payment")
    public ResponseEntity<?> recordPayment(
            @Valid @RequestBody PaymentRequestDTO dto) {

        return ResponseEntity.ok(paymentService.recordPayment(dto));
    }

    // upload payment proof :
    @PostMapping("/{paymentId}/upload-proof")
    @Operation(summary = "Upload Payment Proof File")
    public ResponseEntity<?> uploadProof(
            @PathVariable String paymentId,
            @RequestParam MultipartFile file) {

        return ResponseEntity.ok(paymentService.uploadProof(paymentId, file));
    }
}
