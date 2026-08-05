package com.aaditya.loan_management.dto.response;

import com.aaditya.loan_management.enums.PaymentStatus;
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
public class PaymentResponse {

    private Long id;

    private String loanNumber;

    private Integer emiNumber;

    private BigDecimal amountPaid;

    private LocalDate paymentDate;

    private PaymentStatus paymentStatus;

    private String remarks;

}