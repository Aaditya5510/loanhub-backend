package com.aaditya.loan_management.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChangePasswordRequest {

    @NotBlank(message = "Current password is required.")
    private String currentPassword;

    @Size(
            min = 8,
            max = 20,
            message = "New password must be between 8 and 20 characters."
    )
    @NotBlank(message = "New password is required.")
    private String newPassword;

    @Size(
            min = 8,
            max = 20,
            message = "New password must be between 8 and 20 characters."
    )
    @NotBlank(message = "Confirm password is required")
    private String confirmPassword;


}
