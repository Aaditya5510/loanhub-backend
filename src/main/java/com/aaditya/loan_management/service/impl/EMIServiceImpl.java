package com.aaditya.loan_management.service.impl;

import com.aaditya.loan_management.dto.response.EMIResponse;
import com.aaditya.loan_management.entity.EMI;
import com.aaditya.loan_management.entity.Loan;
import com.aaditya.loan_management.entity.User;
import com.aaditya.loan_management.enums.EMIStatus;
import com.aaditya.loan_management.exception.ResourceNotFoundException;
import com.aaditya.loan_management.mapper.EMIMapper;
import com.aaditya.loan_management.repository.EMIRepository;
import com.aaditya.loan_management.repository.LoanRepository;
import com.aaditya.loan_management.service.EMIService;
import com.aaditya.loan_management.service.UserService;
import com.aaditya.loan_management.util.AmortizationCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EMIServiceImpl implements EMIService {

    private final EMIRepository emiRepository;
    private final LoanRepository loanRepository;
    private final EMIMapper emiMapper;
    private final UserService userService;
    private final AmortizationCalculator amortizationCalculator;

    @Override
    @Transactional
    public void generateEmiSchedule(Loan loan) {

        BigDecimal remainingPrincipal = loan.getPrincipalAmount();

        BigDecimal monthlyInterestRate =
                amortizationCalculator.calculateMonthlyInterestRate(
                        loan.getInterestRate()
                );

        LocalDate dueDate = loan.getDisbursedAt().plusMonths(1);

        for (int emiNumber = 1; emiNumber <= loan.getTenureInMonths(); emiNumber++) {

            BigDecimal interestComponent =
                    amortizationCalculator.calculateInterestComponent(
                            remainingPrincipal,
                            monthlyInterestRate
                    );

            BigDecimal principalComponent =
                    amortizationCalculator.calculatePrincipalComponent(
                            loan.getEmiAmount(),
                            interestComponent
                    );

            remainingPrincipal =
                    amortizationCalculator.calculateRemainingPrincipal(
                            remainingPrincipal,
                            principalComponent
                    );

            EMI emi = EMI.builder()
                    .loan(loan)
                    .emiNumber(emiNumber)
                    .dueDate(dueDate)
                    .emiAmount(loan.getEmiAmount())
                    .principalComponent(principalComponent)
                    .interestComponent(interestComponent)
                    .remainingPrincipal(remainingPrincipal)
                    .emiStatus(EMIStatus.PENDING)
                    .build();

            emiRepository.save(emi);

            dueDate = dueDate.plusMonths(1);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<EMIResponse> getCurrentUserEmis() {

        User user = userService.getAuthenticatedUser();

        List<Loan> loans = loanRepository.findAllByUser(user);

        return loans.stream()
                .flatMap(loan -> emiRepository.findAllByLoan(loan).stream())
                .map(emiMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EMIResponse> getCurrentUserEmisByStatus(EMIStatus emiStatus) {

        User user = userService.getAuthenticatedUser();

        List<Loan> loans = loanRepository.findAllByUser(user);

        return loans.stream()
                .flatMap(loan ->
                        emiRepository.findAllByLoanAndEmiStatus(loan, emiStatus).stream())
                .map(emiMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EMIResponse> getCurrentLoanEmis(String loanNumber) {

        User user = userService.getAuthenticatedUser();

        Loan loan = loanRepository
                .findByLoanNumberAndUser(loanNumber, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan not found."));

        return emiRepository.findAllByLoan(loan)
                .stream()
                .map(emiMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EMIResponse getCurrentLoanEmi(
            String loanNumber,
            Integer emiNumber) {

        User user = userService.getAuthenticatedUser();

        Loan loan = loanRepository
                .findByLoanNumberAndUser(loanNumber, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan not found."));

        EMI emi = emiRepository
                .findByLoanAndEmiNumber(loan, emiNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("EMI not found."));

        return emiMapper.toResponse(emi);
    }

}