package com.aaditya.loan_management.repository;

import com.aaditya.loan_management.entity.EMI;
import com.aaditya.loan_management.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

    public interface PaymentRepository extends JpaRepository<Payment, Long> {

        boolean existsByEmi(EMI emi);

        Optional<Payment> findByEmi(EMI emi);

        List<Payment> findAllByEmiLoan(com.aaditya.loan_management.entity.Loan loan);

    }

