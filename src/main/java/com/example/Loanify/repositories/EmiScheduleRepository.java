package com.example.Loanify.repositories;

import com.example.Loanify.models.entities.EmiSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmiScheduleRepository extends JpaRepository<EmiSchedule,Long> {

    List<EmiSchedule> findByLoanApplication_ApplicationId(String loanId);

    Optional<EmiSchedule> findByEmiId(String emiId);

    List<EmiSchedule> findByLoanApplication_ApplicationIdOrderByInstallmentNumberAsc(String loanId);

}
