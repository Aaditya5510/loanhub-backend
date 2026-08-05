package com.aaditya.loan_management.controller;

import com.aaditya.loan_management.common.ApiResponse;
import com.aaditya.loan_management.dto.request.CreatePaymentRequest;
import com.aaditya.loan_management.dto.response.PaymentResponse;
import com.aaditya.loan_management.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
@Tag(
        name = "Payment",
        description = "APIs for recording and viewing loan payments."
)
public class PaymentController {

    private final PaymentService paymentService;

    @Operation(
            summary = "Record a payment",
            description = "Records a payment for a specific EMI of the authenticated user."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Payment recorded successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Validation failed"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @PostMapping
    public ResponseEntity<ApiResponse<PaymentResponse>> makePayment(
            @Valid @RequestBody CreatePaymentRequest request) {

        PaymentResponse paymentResponse =
                paymentService.makePayment(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(
                                "Payment recorded successfully.",
                                paymentResponse
                        )
                );
    }

    @Operation(
            summary = "Get all payments",
            description = "Fetches all payments made by the authenticated user."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Payments fetched successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @GetMapping
    public ResponseEntity<ApiResponse<List<PaymentResponse>>> getCurrentUserPayments() {

        List<PaymentResponse> payments =
                paymentService.getCurrentUserPayments();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Payments fetched successfully.",
                        payments
                )
        );
    }

    @Operation(
            summary = "Get payment by ID",
            description = "Fetches the details of a specific payment."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Payment fetched successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Payment not found"
            )
    })
    @GetMapping("/{paymentId}")
    public ResponseEntity<ApiResponse<PaymentResponse>> getPaymentById(
            @PathVariable Long paymentId) {

        PaymentResponse paymentResponse =
                paymentService.getPaymentById(paymentId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Payment fetched successfully.",
                        paymentResponse
                )
        );
    }

}