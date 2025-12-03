package com.example.Loanify.repositories;

import com.example.Loanify.models.entities.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<LoanApplication,Long> {

    Optional<LoanApplication> findByApplicationId(String applicationId);

    List<LoanApplication> findByCustomer_CustomerId(String customerId);

}
