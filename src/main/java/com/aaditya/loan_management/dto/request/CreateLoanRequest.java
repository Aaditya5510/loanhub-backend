package com.aaditya.loan_management.dto.request;

import com.aaditya.loan_management.enums.LoanType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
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
public class CreateLoanRequest {

        @NotNull(message = "Loan type is required")
        private LoanType loanType;

        @NotNull(message = "Principal amount is required")
        @DecimalMin(value = "1000.00", message = "Principal amount must be at least ₹1000")
        @Digits(integer = 10, fraction = 2, message = "Invalid principal amount")
        private BigDecimal principalAmount;

        @NotNull(message = "Interest rate is required")
        @DecimalMin(value = "0.01", message = "Interest rate must be greater than 0")
        @DecimalMax(value = "100.00", message = "Interest rate cannot exceed 100")
        @Digits(integer = 3, fraction = 2, message = "Invalid interest rate")
        private BigDecimal interestRate;

        @NotNull(message = "Tenure is required")
        @Min(value = 1, message = "Minimum tenure is 1 month")
        @Max(value = 600, message = "Maximum tenure is 600 months")
        private Integer tenureInMonths;

        @NotNull(message = "Disbursed date is required")
        @PastOrPresent(message = "Disbursed date cannot be in the future")
        private LocalDate disbursedAt;
    }





