package com.aaditya.loan_management.service.impl;

import com.aaditya.loan_management.dto.request.CreateLoanRequest;
import com.aaditya.loan_management.dto.request.UpdateLoanRequest;
import com.aaditya.loan_management.dto.response.LoanResponse;
import com.aaditya.loan_management.entity.Loan;
import com.aaditya.loan_management.entity.User;
import com.aaditya.loan_management.enums.LoanStatus;
import com.aaditya.loan_management.exception.BadRequestException;
import com.aaditya.loan_management.exception.ResourceNotFoundException;
import com.aaditya.loan_management.mapper.LoanMapper;
import com.aaditya.loan_management.repository.LoanRepository;
import com.aaditya.loan_management.service.LoanService;
import com.aaditya.loan_management.service.UserService;
import com.aaditya.loan_management.util.EmiCalculationUtil;
import com.aaditya.loan_management.util.LoanNumberGenerator;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.aaditya.loan_management.service.EMIService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

    @Service
    @RequiredArgsConstructor
    public class LoanServiceImpl implements LoanService {

        private final LoanRepository loanRepository;
        private final LoanMapper loanMapper;
        private final UserService userService;
        private final LoanNumberGenerator loanNumberGenerator;
        private final EmiCalculationUtil emiCalculationUtil;
        private final EMIService emiService;

        @Override
        @Transactional
        public LoanResponse createLoan(CreateLoanRequest request) {

            User user = userService.getAuthenticatedUser();

            Loan loan = loanMapper.toEntity(request);

            String loanNumber;

            do {
                loanNumber = loanNumberGenerator.generateLoanNumber();
            } while (loanRepository.existsByLoanNumber(loanNumber));

            loan.setLoanNumber(loanNumber);

            loan.setUser(user);

            loan.setLoanStatus(LoanStatus.ACTIVE);

            loan.setPaidAmount(BigDecimal.ZERO);

            loan.setRemainingAmount(loan.getPrincipalAmount());

            loan.setEmiAmount(
                    emiCalculationUtil.calculateEmi(
                            loan.getPrincipalAmount(),
                            loan.getInterestRate(),
                            loan.getTenureInMonths()
                    )
            );

            Loan savedLoan = loanRepository.save(loan);

            emiService.generateEmiSchedule(savedLoan);

            return loanMapper.toResponse(savedLoan);
        }

        @Override
        @Transactional(readOnly = true)
        public List<LoanResponse> getCurrentUserLoans() {

            User user = userService.getAuthenticatedUser();

            List<Loan> loans = loanRepository.findAllByUser(user);

            return loans.stream()
                    .map(loanMapper::toResponse)
                    .toList();
        }

        @Override
        @Transactional(readOnly = true)
        public LoanResponse getLoanByLoanNumber(String loanNumber) {

            User user = userService.getAuthenticatedUser();

            Loan loan = loanRepository
                    .findByLoanNumberAndUser(loanNumber, user)
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Loan not found."));

            return loanMapper.toResponse(loan);
        }

        @Override
        @Transactional(readOnly = true)
        public List<LoanResponse> getCurrentUserLoansByStatus(LoanStatus loanStatus) {

            User user = userService.getAuthenticatedUser();

            List<Loan> loans = loanRepository.findAllByUserAndLoanStatus(user, loanStatus);

            return loans.stream()
                    .map(loanMapper::toResponse)
                    .toList();
        }

        @Override
        @Transactional
        public LoanResponse updateLoan(
                String loanNumber,
                UpdateLoanRequest request) {

            User user = userService.getAuthenticatedUser();

            Loan loan = loanRepository
                    .findByLoanNumberAndUser(loanNumber, user)
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Loan not found."));

            loanMapper.updateEntityFromRequest(request, loan);

            loan.setEmiAmount(
                    emiCalculationUtil.calculateEmi(
                            loan.getPrincipalAmount(),
                            loan.getInterestRate(),
                            loan.getTenureInMonths()
                    )
            );

            Loan updatedLoan = loanRepository.save(loan);

            return loanMapper.toResponse(updatedLoan);
        }

        @Override
        @Transactional
        public LoanResponse closeLoan(String loanNumber) {

            User user = userService.getAuthenticatedUser();

            Loan loan = loanRepository
                    .findByLoanNumberAndUser(loanNumber, user)
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Loan not found."));



            if (loan.getLoanStatus() == LoanStatus.CLOSED) {
                throw new BadRequestException("Loan is already closed.");
            }

            if (loan.getRemainingAmount().compareTo(BigDecimal.ZERO) > 0) {
                throw new BadRequestException("Cannot close loan with pending amount.");
            }

            loan.setLoanStatus(LoanStatus.CLOSED);
            loan.setClosedAt(LocalDate.now());

            Loan updatedLoan = loanRepository.save(loan);

            return loanMapper.toResponse(updatedLoan);
        }



        // jo hume code ko clean rakhne ke liyea LoanService se methods remove kra tha uske wajah se

       /* @Override
        public LoanResponse getLoanByLoanNumber(String loanNumber) {
            throw new UnsupportedOperationException("Will be implemented in Get Loan feature.");
        }

        @Override
        public List<LoanResponse> getCurrentUserLoans() {
            throw new UnsupportedOperationException("Will be implemented in Get Loan feature.");
        }

        @Override
        public List<LoanResponse> getCurrentUserLoansByStatus(String loanStatus) {
            throw new UnsupportedOperationException("Will be implemented in Get Loan feature.");
        }

        */
    }

