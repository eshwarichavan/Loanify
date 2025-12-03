package com.example.Loanify.services;

import com.example.Loanify.exceptions.CustomException;
import com.example.Loanify.models.entities.EmiSchedule;
import com.example.Loanify.models.entities.LoanApplication;
import com.example.Loanify.models.enums.EmiStatus;
import com.example.Loanify.repositories.EmiScheduleRepository;
import com.example.Loanify.repositories.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class EmiGenerationServiceImpl {

    @Autowired
    private EmiScheduleRepository emiScheduleRepository;

    @Autowired
    private LoanRepository loanRepository;

    private static final int SCALE = 2;
    private static final RoundingMode RM = RoundingMode.HALF_UP;

    public void generateForApprovedLoan(LoanApplication loan, LocalDateTime approvedAt) {

        List<EmiSchedule> existing = emiScheduleRepository.findByLoanApplication_ApplicationId(loan.getApplicationId());
        if (existing != null && !existing.isEmpty()) {
            throw new CustomException("EMI schedule already exists for this loan", HttpStatus.BAD_REQUEST);
        }

        BigDecimal P = loan.getApprovedAmount();
        int N = loan.getTermsMonth();
        BigDecimal annualRate = loan.getInterestRatePercent();

        BigDecimal R = annualRate
                .divide(BigDecimal.valueOf(12), 10, RM)
                .divide(BigDecimal.valueOf(100), 10, RM);

        BigDecimal onePlusRPowN = pow(BigDecimal.ONE.add(R), N, 10);
        BigDecimal emi = P.multiply(R).multiply(onePlusRPowN)
                .divide(onePlusRPowN.subtract(BigDecimal.ONE), SCALE, RM);

        BigDecimal outstanding = P;
        LocalDateTime baseDate = approvedAt;

        for (int m = 1; m <= N; m++) {

            BigDecimal interest = outstanding.multiply(R).setScale(SCALE, RM);
            BigDecimal principal = emi.subtract(interest).setScale(SCALE, RM);

            if (m == N) {
                principal = outstanding;
                emi = principal.add(interest);
            }

            BigDecimal total = principal.add(interest).setScale(SCALE, RM);

            LocalDateTime dueDate = safeAddMonthsPreserveMonthEnd(baseDate, m);

            EmiSchedule emiRow = EmiSchedule.builder()
                    .emiId(UUID.randomUUID().toString())
                    .loanApplication(loan)
                    .installmentNumber(m)
                    .dueDate(dueDate)
                    .principalDue(principal)
                    .interestDue(interest)
                    .feesDue(BigDecimal.ZERO)
                    .totalAmount(total)
                    .outstandingAmount(outstanding.subtract(principal).max(BigDecimal.ZERO))
                    .status(EmiStatus.PENDING)
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();

            emiScheduleRepository.save(emiRow);

            outstanding = outstanding.subtract(principal).setScale(SCALE, RM);
        }
    }




    // helper: BigDecimal pow with precision
    private BigDecimal pow(BigDecimal base, int exp, int precision) {
        BigDecimal result = BigDecimal.ONE;
        for (int i = 0; i < exp; i++) result = result.multiply(base);
        return result.setScale(precision, RM);
    }


    private LocalDateTime safeAddMonthsPreserveMonthEnd(LocalDateTime base, int monthsToAdd) {

        LocalDate baseDate = base.toLocalDate();
        int dayOfMonth = baseDate.getDayOfMonth();
        LocalDate candidate = baseDate.plusMonths(monthsToAdd);
        int lastDayOfCandidate = candidate.lengthOfMonth();

        LocalDate finalDate = (dayOfMonth == baseDate.lengthOfMonth())
                ? candidate.withDayOfMonth(lastDayOfCandidate)
                : candidate.withDayOfMonth(Math.min(dayOfMonth, lastDayOfCandidate));

        return LocalDateTime.of(finalDate, base.toLocalTime());
    }
}
