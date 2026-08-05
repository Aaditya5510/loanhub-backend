package com.aaditya.loan_management.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponse {

    private Integer totalLoans;

    private Integer activeLoans;

    private Integer closedLoans;

    private BigDecimal totalBorrowedAmount;

    private BigDecimal totalPaidAmount;

    private BigDecimal totalOutstandingAmount;

    private BigDecimal totalMonthlyEmi;

    private Integer upcomingEmiCount;

    private LocalDate nextEmiDueDate;

    private String nextLoanNumber;

    private BigDecimal nextEmiAmount;

    private List<RecentPaymentResponse> recentPayments;

}