package com.aaditya.loan_management.controller;

import com.aaditya.loan_management.common.ApiResponse;
import com.aaditya.loan_management.dto.request.CreateLoanRequest;
import com.aaditya.loan_management.dto.request.UpdateLoanRequest;
import com.aaditya.loan_management.dto.response.LoanResponse;
import com.aaditya.loan_management.enums.LoanStatus;
import com.aaditya.loan_management.service.LoanService;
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
@RequestMapping("/api/v1/loans")
@RequiredArgsConstructor
@Tag(
        name = "Loan",
        description = "APIs for managing user loans."
)
public class LoanController {

    private final LoanService loanService;

    @Operation(
            summary = "Create a new loan",
            description = "Creates a new loan for the authenticated user and automatically generates the EMI schedule."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Loan created successfully"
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
    public ResponseEntity<ApiResponse<LoanResponse>> createLoan(
            @Valid @RequestBody CreateLoanRequest request) {

        LoanResponse response = loanService.createLoan(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Loan created successfully.",
                        response
                ));
    }

    @Operation(
            summary = "Get all loans",
            description = "Fetches all loans belonging to the authenticated user."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Loans fetched successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @GetMapping
    public ResponseEntity<ApiResponse<List<LoanResponse>>> getCurrentUserLoans() {

        List<LoanResponse> loans = loanService.getCurrentUserLoans();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Loans fetched successfully.",
                        loans
                )
        );
    }

    @Operation(
            summary = "Get loans by status",
            description = "Fetches loans filtered by loan status for the authenticated user."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Loans fetched successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid loan status"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @GetMapping("/status/{loanStatus}")
    public ResponseEntity<ApiResponse<List<LoanResponse>>> getCurrentUserLoansByStatus(
            @PathVariable LoanStatus loanStatus) {

        List<LoanResponse> loans =
                loanService.getCurrentUserLoansByStatus(loanStatus);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Loans fetched successfully.",
                        loans
                )
        );
    }

    @Operation(
            summary = "Get loan by loan number",
            description = "Fetches a specific loan using its unique loan number."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Loan fetched successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Loan not found"
            )
    })
    @GetMapping("/{loanNumber}")
    public ResponseEntity<ApiResponse<LoanResponse>> getLoanByLoanNumber(
            @PathVariable String loanNumber) {

        LoanResponse loanResponse =
                loanService.getLoanByLoanNumber(loanNumber);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Loan fetched successfully.",
                        loanResponse
                )
        );
    }

    @Operation(
            summary = "Update loan",
            description = "Updates the details of an existing loan."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Loan updated successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Validation failed"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Loan not found"
            )
    })
    @PutMapping("/{loanNumber}")
    public ResponseEntity<ApiResponse<LoanResponse>> updateLoan(
            @PathVariable String loanNumber,
            @Valid @RequestBody UpdateLoanRequest request) {

        LoanResponse loanResponse =
                loanService.updateLoan(loanNumber, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Loan updated successfully.",
                        loanResponse
                )
        );
    }

    @Operation(
            summary = "Close loan",
            description = "Marks an active loan as closed."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Loan closed successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Loan not found"
            )
    })
    @PatchMapping("/{loanNumber}/close")
    public ResponseEntity<ApiResponse<LoanResponse>> closeLoan(
            @PathVariable String loanNumber) {

        LoanResponse loanResponse = loanService.closeLoan(loanNumber);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Loan closed successfully.",
                        loanResponse
                )
        );
    }

}