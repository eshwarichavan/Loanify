package com.example.Loanify.repositories;

import com.example.Loanify.models.entities.PaymentProof;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentProofRepository extends JpaRepository<PaymentProof,Long> {
}
