package com.aaditya.loan_management.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatePaymentRequest {

    @NotBlank(message = "Loan number is required.")
    private String loanNumber;

    @NotNull(message = "EMI number is required.")
    @Min(value = 1, message = "EMI number must be greater than 0.")
    private Integer emiNumber;

}