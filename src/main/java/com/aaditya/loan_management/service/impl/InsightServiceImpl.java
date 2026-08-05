package com.aaditya.loan_management.service.impl;

import com.aaditya.loan_management.dto.response.InsightResponse;
import com.aaditya.loan_management.entity.Loan;
import com.aaditya.loan_management.entity.User;
import com.aaditya.loan_management.enums.LoanStatus;
import com.aaditya.loan_management.repository.LoanRepository;
import com.aaditya.loan_management.service.InsightService;
import com.aaditya.loan_management.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InsightServiceImpl implements InsightService {

    private final LoanRepository loanRepository;
    private final UserService userService;

    @Override
    @Transactional(readOnly = true)
    public InsightResponse getCurrentUserInsights() {

        User user = userService.getAuthenticatedUser();

        List<Loan> loans = loanRepository.findAllByUser(user);

        int activeLoanCount = (int) loans.stream()
                .filter(loan -> loan.getLoanStatus() == LoanStatus.ACTIVE)
                .count();

        int closedLoanCount = (int) loans.stream()
                .filter(loan -> loan.getLoanStatus() == LoanStatus.CLOSED)
                .count();

        BigDecimal totalBorrowedAmount = loans.stream()
                .map(Loan::getPrincipalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalOutstandingAmount = loans.stream()
                .map(Loan::getRemainingAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalPaidAmount = loans.stream()
                .map(Loan::getPaidAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal repaymentProgressPercentage = BigDecimal.ZERO;

        if (totalBorrowedAmount.compareTo(BigDecimal.ZERO) > 0) {

            repaymentProgressPercentage = totalPaidAmount
                    .multiply(BigDecimal.valueOf(100))
                    .divide(totalBorrowedAmount, 2, RoundingMode.HALF_UP);
        }

        String repaymentStatus = String.format(
                "You have repaid %.2f%% of your total borrowed amount.",
                repaymentProgressPercentage.doubleValue()
        );

        String loanPortfolioHealth;

        if (totalOutstandingAmount.compareTo(BigDecimal.valueOf(1000000)) > 0) {

            loanPortfolioHealth =
                    "Your loan portfolio currently requires attention due to a high outstanding balance.";

        } else if (activeLoanCount >= 3) {

            loanPortfolioHealth =
                    "You are managing multiple active loans. Keep tracking your EMIs carefully.";

        } else if (activeLoanCount == 0) {

            loanPortfolioHealth =
                    "Excellent! You have no active loans.";

        } else {

            loanPortfolioHealth =
                    "Your loan portfolio is currently in a healthy state.";
        }

        List<String> recommendations = new ArrayList<>();

        if (repaymentProgressPercentage.compareTo(BigDecimal.valueOf(25)) < 0) {
            recommendations.add("Continue paying your EMIs on time to improve your repayment progress.");
        }

        if (activeLoanCount >= 3) {
            recommendations.add("Avoid taking new loans until some existing loans are closed.");
        }

        if (totalOutstandingAmount.compareTo(BigDecimal.valueOf(1000000)) > 0) {
            recommendations.add("Consider reducing your outstanding debt to improve financial health.");
        }

        if (closedLoanCount > 0) {
            recommendations.add("Great job! Continue maintaining your repayment discipline.");
        }

        if (recommendations.isEmpty()) {
            recommendations.add("Your loan portfolio looks healthy. Keep maintaining timely EMI payments.");
        }

        return InsightResponse.builder()
                .activeLoanCount(activeLoanCount)
                .closedLoanCount(closedLoanCount)
                .totalBorrowedAmount(totalBorrowedAmount)
                .totalOutstandingAmount(totalOutstandingAmount)
                .totalPaidAmount(totalPaidAmount)
                .repaymentProgressPercentage(repaymentProgressPercentage)
                .repaymentStatus(repaymentStatus)
                .loanPortfolioHealth(loanPortfolioHealth)
                .recommendations(recommendations)
                .build();
    }
}