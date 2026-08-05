package com.aaditya.loan_management.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class UpdateLoanRequest {

        @NotNull(message = "Interest rate is required.")
        @DecimalMin(value = "0.01", message = "Interest rate must be greater than 0.")
        @DecimalMax(value = "100.00", message = "Interest rate cannot exceed 100.")
        @Digits(integer = 3, fraction = 2, message = "Invalid interest rate.")
        private BigDecimal interestRate;

        @NotNull(message = "Tenure is required.")
        @Min(value = 1, message = "Minimum tenure is 1 month.")
        @Max(value = 600, message = "Maximum tenure is 600 months.")
        private Integer tenureInMonths;

        @NotNull(message = "Disbursed date is required.")
        @PastOrPresent(message = "Disbursed date cannot be in the future.")
        private LocalDate disbursedAt;
    }

