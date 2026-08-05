package com.aaditya.loan_management.mapper;

import com.aaditya.loan_management.dto.response.PaymentResponse;
import com.aaditya.loan_management.entity.Payment;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    public PaymentResponse toResponse(Payment payment) {

        return PaymentResponse.builder()
                .id(payment.getId())
                .loanNumber(payment.getEmi().getLoan().getLoanNumber())
                .emiNumber(payment.getEmi().getEmiNumber())
                .amountPaid(payment.getAmountPaid())
                .paymentDate(payment.getPaymentDate())
                .paymentStatus(payment.getPaymentStatus())
                .remarks(payment.getRemarks())
                .build();
    }

}