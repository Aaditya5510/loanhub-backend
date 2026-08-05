package com.aaditya.loan_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsightResponse {

    private Integer activeLoanCount;

    private Integer closedLoanCount;

    private BigDecimal totalBorrowedAmount;

    private BigDecimal totalOutstandingAmount;

    private BigDecimal totalPaidAmount;

    private BigDecimal repaymentProgressPercentage;

    private String repaymentStatus;

    private String loanPortfolioHealth;

    private List<String> recommendations;

}