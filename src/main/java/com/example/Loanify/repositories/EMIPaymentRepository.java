package com.example.Loanify.repositories;

import com.example.Loanify.models.entities.EmiPayment;
import com.example.Loanify.models.entities.PaymentProof;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EMIPaymentRepository extends JpaRepository<EmiPayment,Long> {

    Optional<EmiPayment> findByEmiPaymentId(String paymentId);
}
