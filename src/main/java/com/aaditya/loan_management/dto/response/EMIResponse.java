package com.aaditya.loan_management.dto.response;

import com.aaditya.loan_management.enums.EMIStatus;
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
    public class EMIResponse {

        private Long id;

        private Integer emiNumber;

        private LocalDate dueDate;

        private BigDecimal emiAmount;

        private BigDecimal principalComponent;

        private BigDecimal interestComponent;

        private BigDecimal remainingPrincipal;

        private EMIStatus emiStatus;

    }

