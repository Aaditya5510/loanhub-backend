package com.aaditya.loan_management.service;

import com.aaditya.loan_management.dto.response.EMIResponse;
import com.aaditya.loan_management.entity.Loan;
import com.aaditya.loan_management.enums.EMIStatus;

import java.util.List;

public interface EMIService {

    void generateEmiSchedule(Loan loan);

    List<EMIResponse> getCurrentUserEmis();

    List<EMIResponse> getCurrentUserEmisByStatus(
            EMIStatus emiStatus
    );

    List<EMIResponse> getCurrentLoanEmis(
            String loanNumber
    );

    EMIResponse getCurrentLoanEmi(
            String loanNumber,
            Integer emiNumber
    );

}


