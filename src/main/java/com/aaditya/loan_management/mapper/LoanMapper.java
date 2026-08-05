package com.aaditya.loan_management.mapper;

import com.aaditya.loan_management.dto.request.CreateLoanRequest;
import com.aaditya.loan_management.dto.request.UpdateLoanRequest;
import com.aaditya.loan_management.dto.response.LoanResponse;
import com.aaditya.loan_management.entity.Loan;
import org.springframework.stereotype.Component;

    @Component
    public class LoanMapper {

        public Loan toEntity(CreateLoanRequest request) {

            /*
            if (request == null) {
                return null;
            }

             */

            return Loan.builder()
                    .loanType(request.getLoanType())
                    .principalAmount(request.getPrincipalAmount())
                    .interestRate(request.getInterestRate())
                    .tenureInMonths(request.getTenureInMonths())
                    .disbursedAt(request.getDisbursedAt())
                    .build();
        }

        public LoanResponse toResponse(Loan loan) {

            /*

            if (loan == null) {
                return null;
            }

             */

            return LoanResponse.builder()
                    .id(loan.getId())
                    .loanNumber(loan.getLoanNumber())
                    .loanType(loan.getLoanType())
                    .loanStatus(loan.getLoanStatus())
                    .principalAmount(loan.getPrincipalAmount())
                    .interestRate(loan.getInterestRate())
                    .tenureInMonths(loan.getTenureInMonths())
                    .disbursedAt(loan.getDisbursedAt())
                    .closedAt(loan.getClosedAt())
                    .emiAmount(loan.getEmiAmount())
                    .paidAmount(loan.getPaidAmount())
                    .remainingAmount(loan.getRemainingAmount())
                    .build();
        }

        public void updateEntityFromRequest(
                UpdateLoanRequest request,
                Loan loan) {

            loan.setInterestRate(request.getInterestRate());
            loan.setTenureInMonths(request.getTenureInMonths());
            loan.setDisbursedAt(request.getDisbursedAt());
        }

    }

