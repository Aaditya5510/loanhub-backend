package com.aaditya.loan_management.controller;

import com.aaditya.loan_management.common.ApiResponse;
import com.aaditya.loan_management.dto.request.ChangePasswordRequest;
import com.aaditya.loan_management.dto.request.UpdateUserRequest;
import com.aaditya.loan_management.dto.response.UserResponse;
import com.aaditya.loan_management.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(
        name = "User",
        description = "APIs for managing the authenticated user's profile."
)
public class UserController {

    private final UserService userService;

    @Operation(
            summary = "Get current user profile",
            description = "Fetches the profile details of the currently authenticated user."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "User profile fetched successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser() {

        UserResponse userResponse = userService.getCurrentUser();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "User profile fetched successfully.",
                        userResponse
                )
        );
    }

    @Operation(
            summary = "Update user profile",
            description = "Updates the profile information of the authenticated user."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Profile updated successfully"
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
    @PutMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> updateProfile(
            @Valid @RequestBody UpdateUserRequest request) {

        UserResponse userResponse = userService.updateProfile(request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Profile updated successfully.",
                        userResponse
                )
        );
    }

    @Operation(
            summary = "Change user password",
            description = "Changes the password of the authenticated user."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Password changed successfully"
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
    @PutMapping("/change-password")
    public ResponseEntity<ApiResponse<UserResponse>> changePassword(
            @Valid @RequestBody ChangePasswordRequest request) {

        UserResponse userResponse = userService.changePassword(request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Password changed successfully.",
                        userResponse
                )
        );
    }
}