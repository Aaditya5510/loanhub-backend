package com.aaditya.loan_management.service;

import com.aaditya.loan_management.dto.request.CreatePaymentRequest;
import com.aaditya.loan_management.dto.response.PaymentResponse;

import java.util.List;

public interface PaymentService {

    PaymentResponse makePayment(
            CreatePaymentRequest request
    );

    List<PaymentResponse> getCurrentUserPayments();

    PaymentResponse getPaymentById(
            Long paymentId
    );

}