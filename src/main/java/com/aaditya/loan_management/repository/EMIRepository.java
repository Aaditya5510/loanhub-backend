package com.aaditya.loan_management.repository;

import com.aaditya.loan_management.entity.EMI;
import com.aaditya.loan_management.entity.Loan;
import com.aaditya.loan_management.enums.EMIStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

    public interface EMIRepository extends JpaRepository<EMI, Long> {

        List<EMI> findAllByLoan(Loan loan);

        List<EMI> findAllByLoanAndEmiStatus(
                Loan loan,
                EMIStatus emiStatus
        );

        Optional<EMI> findByLoanAndEmiNumber(
                Loan loan,
                Integer emiNumber
        );

    }

