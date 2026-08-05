package com.aaditya.loan_management.controller;

import com.aaditya.loan_management.common.ApiResponse;
import com.aaditya.loan_management.dto.response.EMIResponse;
import com.aaditya.loan_management.enums.EMIStatus;
import com.aaditya.loan_management.service.EMIService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/emis")
@RequiredArgsConstructor
@Tag(
        name = "EMI",
        description = "APIs for managing and tracking loan EMIs."
)
public class EMIController {

    private final EMIService emiService;

    @Operation(
            summary = "Get all EMIs",
            description = "Fetches all EMIs of the authenticated user."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "EMIs fetched successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @GetMapping
    public ResponseEntity<ApiResponse<List<EMIResponse>>> getCurrentUserEmis() {

        List<EMIResponse> emis = emiService.getCurrentUserEmis();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "EMIs fetched successfully.",
                        emis
                )
        );
    }

    @Operation(
            summary = "Get EMIs by status",
            description = "Fetches EMIs filtered by status for the authenticated user."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "EMIs fetched successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid EMI status"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @GetMapping("/status/{emiStatus}")
    public ResponseEntity<ApiResponse<List<EMIResponse>>> getCurrentUserEmisByStatus(
            @PathVariable EMIStatus emiStatus) {

        List<EMIResponse> emis =
                emiService.getCurrentUserEmisByStatus(emiStatus);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "EMIs fetched successfully.",
                        emis
                )
        );
    }

    @Operation(
            summary = "Get loan EMI schedule",
            description = "Fetches the complete EMI schedule for a specific loan."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Loan EMIs fetched successfully"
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
    @GetMapping("/loan/{loanNumber}")
    public ResponseEntity<ApiResponse<List<EMIResponse>>> getCurrentLoanEmis(
            @PathVariable String loanNumber) {

        List<EMIResponse> emis =
                emiService.getCurrentLoanEmis(loanNumber);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Loan EMIs fetched successfully.",
                        emis
                )
        );
    }

    @Operation(
            summary = "Get EMI details",
            description = "Fetches a specific EMI using loan number and EMI number."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "EMI fetched successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "EMI not found"
            )
    })
    @GetMapping("/loan/{loanNumber}/{emiNumber}")
    public ResponseEntity<ApiResponse<EMIResponse>> getCurrentLoanEmi(
            @PathVariable String loanNumber,
            @PathVariable Integer emiNumber) {

        EMIResponse emiResponse =
                emiService.getCurrentLoanEmi(
                        loanNumber,
                        emiNumber
                );

        return ResponseEntity.ok(
                ApiResponse.success(
                        "EMI fetched successfully.",
                        emiResponse
                )
        );
    }

}