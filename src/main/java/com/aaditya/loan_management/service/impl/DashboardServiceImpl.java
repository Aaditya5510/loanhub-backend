package com.aaditya.loan_management.service.impl;

import com.aaditya.loan_management.dto.response.DashboardResponse;
import com.aaditya.loan_management.dto.response.RecentPaymentResponse;
import com.aaditya.loan_management.entity.EMI;
import com.aaditya.loan_management.entity.Loan;
import com.aaditya.loan_management.entity.Payment;
import com.aaditya.loan_management.entity.User;
import com.aaditya.loan_management.enums.EMIStatus;
import com.aaditya.loan_management.enums.LoanStatus;
import com.aaditya.loan_management.repository.EMIRepository;
import com.aaditya.loan_management.repository.LoanRepository;
import com.aaditya.loan_management.repository.PaymentRepository;
import com.aaditya.loan_management.service.DashboardService;
import com.aaditya.loan_management.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final LoanRepository loanRepository;
    private final EMIRepository emiRepository;
    private final PaymentRepository paymentRepository;
    private final UserService userService;

    @Override
    @Transactional(readOnly = true)
    public DashboardResponse getCurrentUserDashboard() {

        User user = userService.getAuthenticatedUser();

        List<Loan> loans = loanRepository.findAllByUser(user);

        BigDecimal totalBorrowedAmount = loans.stream()
                .map(Loan::getPrincipalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalPaidAmount = loans.stream()
                .map(Loan::getPaidAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalOutstandingAmount = loans.stream()
                .map(Loan::getRemainingAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalMonthlyEmi = loans.stream()
                .filter(loan -> loan.getLoanStatus() == LoanStatus.ACTIVE)
                .map(Loan::getEmiAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<EMI> pendingEmis = loans.stream()
                .flatMap(loan ->
                        emiRepository.findAllByLoanAndEmiStatus(
                                loan,
                                EMIStatus.PENDING
                        ).stream())
                .toList();

        EMI nextUpcomingEmi = pendingEmis.stream()
                .min(Comparator.comparing(EMI::getDueDate))
                .orElse(null);

        LocalDate nextEmiDueDate = nextUpcomingEmi != null
                ? nextUpcomingEmi.getDueDate()
                : null;

        String nextLoanNumber = nextUpcomingEmi != null
                ? nextUpcomingEmi.getLoan().getLoanNumber()
                : null;

        BigDecimal nextEmiAmount = nextUpcomingEmi != null
                ? nextUpcomingEmi.getEmiAmount()
                : BigDecimal.ZERO;

        List<RecentPaymentResponse> recentPayments = loans.stream()
                .flatMap(loan ->
                        paymentRepository.findAllByEmiLoan(loan).stream())
                .sorted(
                        Comparator.comparing(Payment::getPaymentDate)
                                .reversed()
                )
                .limit(5)
                .map(payment ->
                        RecentPaymentResponse.builder()
                                .loanNumber(payment.getEmi().getLoan().getLoanNumber())
                                .emiNumber(payment.getEmi().getEmiNumber())
                                .amountPaid(payment.getAmountPaid())
                                .paymentDate(payment.getPaymentDate())
                                .build()
                )
                .toList();

        return DashboardResponse.builder()
                .totalLoans(loans.size())
                .activeLoans(
                        (int) loans.stream()
                                .filter(loan ->
                                        loan.getLoanStatus() == LoanStatus.ACTIVE)
                                .count()
                )
                .closedLoans(
                        (int) loans.stream()
                                .filter(loan ->
                                        loan.getLoanStatus() == LoanStatus.CLOSED)
                                .count()
                )
                .totalBorrowedAmount(totalBorrowedAmount)
                .totalPaidAmount(totalPaidAmount)
                .totalOutstandingAmount(totalOutstandingAmount)
                .totalMonthlyEmi(totalMonthlyEmi)
                .upcomingEmiCount(pendingEmis.size())
                .nextEmiDueDate(nextEmiDueDate)
                .nextLoanNumber(nextLoanNumber)
                .nextEmiAmount(nextEmiAmount)
                .recentPayments(recentPayments)
                .build();
    }

}