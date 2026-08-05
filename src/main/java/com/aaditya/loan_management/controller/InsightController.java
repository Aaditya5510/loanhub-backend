package com.aaditya.loan_management.controller;

import com.aaditya.loan_management.common.ApiResponse;
import com.aaditya.loan_management.dto.response.InsightResponse;
import com.aaditya.loan_management.service.InsightService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/insights")
@RequiredArgsConstructor
@Tag(
        name = "Insights",
        description = "APIs for viewing financial insights and loan analytics."
)
public class InsightController {

    private final InsightService insightService;

    @Operation(
            summary = "Get financial insights",
            description = "Fetches personalized financial insights, repayment statistics, loan portfolio health and recommendations for the authenticated user."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Insights fetched successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @GetMapping
    public ResponseEntity<ApiResponse<InsightResponse>> getCurrentUserInsights() {

        InsightResponse insights =
                insightService.getCurrentUserInsights();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Insights fetched successfully.",
                        insights
                )
        );
    }

}