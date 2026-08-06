package com.aaditya.loan_management.service;

import com.aaditya.loan_management.dto.request.CreateLoanRequest;
import com.aaditya.loan_management.dto.request.UpdateLoanRequest;
import com.aaditya.loan_management.dto.response.LoanResponse;
import com.aaditya.loan_management.enums.LoanStatus;

import java.util.List;

    public interface LoanService {

        LoanResponse createLoan(CreateLoanRequest request);

        List<LoanResponse> getCurrentUserLoans();

        LoanResponse getLoanByLoanNumber(String loanNumber);

        List<LoanResponse> getCurrentUserLoansByStatus(LoanStatus loanStatus);

        LoanResponse updateLoan(
                String loanNumber,
                UpdateLoanRequest request
        );

        LoanResponse closeLoan(String loanNumber);

    }


