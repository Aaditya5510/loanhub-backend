package com.aaditya.loan_management.service.impl;

import com.aaditya.loan_management.dto.request.CreatePaymentRequest;
import com.aaditya.loan_management.dto.response.PaymentResponse;
import com.aaditya.loan_management.entity.EMI;
import com.aaditya.loan_management.entity.Loan;
import com.aaditya.loan_management.entity.Payment;
import com.aaditya.loan_management.entity.User;
import com.aaditya.loan_management.enums.EMIStatus;
import com.aaditya.loan_management.enums.LoanStatus;
import com.aaditya.loan_management.enums.PaymentStatus;
import com.aaditya.loan_management.exception.BadRequestException;
import com.aaditya.loan_management.exception.ResourceNotFoundException;
import com.aaditya.loan_management.mapper.PaymentMapper;
import com.aaditya.loan_management.repository.EMIRepository;
import com.aaditya.loan_management.repository.LoanRepository;
import com.aaditya.loan_management.repository.PaymentRepository;
import com.aaditya.loan_management.service.PaymentService;
import com.aaditya.loan_management.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final LoanRepository loanRepository;
    private final EMIRepository emiRepository;
    private final PaymentMapper paymentMapper;
    private final UserService userService;

    @Override
    @Transactional
    public PaymentResponse makePayment(CreatePaymentRequest request) {

        User user = userService.getAuthenticatedUser();

        Loan loan = loanRepository
                .findByLoanNumberAndUser(request.getLoanNumber(), user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan not found."));

        EMI emi = emiRepository
                .findByLoanAndEmiNumber(loan, request.getEmiNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException("EMI not found."));

        if (paymentRepository.existsByEmi(emi)) {
            throw new BadRequestException("Payment already exists for this EMI.");
        }

        Payment payment = Payment.builder()
                .emi(emi)
                .amountPaid(emi.getEmiAmount())
                .paymentDate(LocalDate.now())
                .paymentStatus(PaymentStatus.SUCCESS)
                .remarks("EMI Paid Successfully")
                .build();

        Payment savedPayment = paymentRepository.save(payment);

        emi.setEmiStatus(EMIStatus.PAID);
        emiRepository.save(emi);

        loan.setPaidAmount(
                loan.getPaidAmount().add(emi.getEmiAmount())
        );

        loan.setRemainingAmount(
                loan.getRemainingAmount().subtract(emi.getEmiAmount())
        );

        if (loan.getRemainingAmount().compareTo(BigDecimal.ZERO) <= 0) {
            loan.setLoanStatus(LoanStatus.CLOSED);
            loan.setClosedAt(LocalDate.now());
        }

        loanRepository.save(loan);

        return paymentMapper.toResponse(savedPayment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentResponse> getCurrentUserPayments() {

        User user = userService.getAuthenticatedUser();

        return loanRepository.findAllByUser(user)
                .stream()
                .flatMap(loan -> paymentRepository.findAllByEmiLoan(loan).stream())
                .map(paymentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentResponse getPaymentById(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found."));

        return paymentMapper.toResponse(payment);
    }

}
