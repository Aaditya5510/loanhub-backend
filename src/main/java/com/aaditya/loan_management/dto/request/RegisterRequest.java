package com.aaditya.loan_management.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {

    @NotBlank(message = "Full name is required")
    @Size(max=100, message = "Full name cannot exceed 100 characters")
    private String fullName;


    @NotBlank(message = "Email is required")
    @Email(message ="Invalid email format")
    private String email;

    @NotBlank(message = "password is required")
    @Size(min=8, max=20, message = "Password must be between 8 and 20 characters")
    private String password;

    @NotBlank(message ="Phone number is required")
    @Pattern(
            regexp="^[6-9]\\d{9}$",
            message = "Invalid phone number"

    )
    private String phoneNumber;

}
