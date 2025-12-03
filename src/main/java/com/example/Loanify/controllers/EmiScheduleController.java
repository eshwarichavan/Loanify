package com.example.Loanify.controllers;

import com.example.Loanify.exceptions.CustomException;
import com.example.Loanify.models.dtos.EmiDTO;
import com.example.Loanify.models.entities.EmiSchedule;
import com.example.Loanify.repositories.EmiScheduleRepository;
import com.example.Loanify.services.EmiScheduleServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emi")
@Tag(name = "EMI API", description ="This is EMI controller API to manage all the operations of EMI schedule.")
public class EmiScheduleController {

    @Autowired
    private EmiScheduleServiceImpl emiService;

    @Autowired
    private EmiScheduleRepository emiRepo;

    @PostMapping("/generate/{loanId}")
    @Operation(summary = "EMI generate after approval of loanId")
    public ResponseEntity<?> generate(@PathVariable String loanId) {
        return ResponseEntity.ok(emiService.generateEmiSchedule(loanId));
    }

//    @GetMapping("/{loanId}")
//    @Operation(summary = "get list of EMI")
//    public ResponseEntity<?> getEmiList(@PathVariable String loanId) {
//        return ResponseEntity.ok(emiService.getEmiByLoan(loanId));
//    }


    @GetMapping("/loan/{loanId}")
    @Operation(summary = "get list of EMI schedule")
    public ResponseEntity<List<EmiDTO>> getEmiSchedule(@PathVariable String loanId) {

        List<EmiSchedule> list = emiRepo.findByLoanApplication_ApplicationIdOrderByInstallmentNumberAsc(loanId);
        if (list == null || list.isEmpty()) {
            throw new CustomException("No EMI schedule found for loan", HttpStatus.NOT_FOUND);
        }

        List<EmiDTO> dtos = list.stream()
                .map(e -> EmiDTO.builder()
                        .emiId(e.getEmiId())
                        .emiNumber(e.getInstallmentNumber())
                        .dueDate(e.getDueDate())
                        .principalComponent(e.getPrincipalDue())
                        .interestComponent(e.getInterestDue())
                        .emiAmount(e.getTotalAmount())
                        .status(e.getStatus().name())
                        .build())
                .toList();

        return ResponseEntity.ok(dtos);
    }
}
