package com.aaditya.loan_management.dto.response;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class RecentPaymentResponse {

        private String loanNumber;

        private Integer emiNumber;

        private BigDecimal amountPaid;

        private LocalDate paymentDate;

    }

