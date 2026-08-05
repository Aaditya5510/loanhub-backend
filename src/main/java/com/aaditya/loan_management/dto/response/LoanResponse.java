package com.aaditya.loan_management.dto.response;

import com.aaditya.loan_management.enums.LoanStatus;
import com.aaditya.loan_management.enums.LoanType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class LoanResponse {

        private Long id;

        private String loanNumber;

        private LoanType loanType;

        private LoanStatus loanStatus;

        private BigDecimal principalAmount;

        private BigDecimal interestRate;

        private Integer tenureInMonths;

        private LocalDate disbursedAt;

        private LocalDate closedAt;

        private BigDecimal emiAmount;

        private BigDecimal paidAmount;

        private BigDecimal remainingAmount;
    }


