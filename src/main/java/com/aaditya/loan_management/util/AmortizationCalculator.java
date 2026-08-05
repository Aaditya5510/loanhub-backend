package com.aaditya.loan_management.util;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Component
public class AmortizationCalculator {

    private static final MathContext MATH_CONTEXT = new MathContext(15);

    public BigDecimal calculateMonthlyInterestRate(
            BigDecimal annualInterestRate) {

        return annualInterestRate
                .divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP)
                .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateInterestComponent(
            BigDecimal remainingPrincipal,
            BigDecimal monthlyInterestRate) {

        return remainingPrincipal
                .multiply(monthlyInterestRate, MATH_CONTEXT)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculatePrincipalComponent(
            BigDecimal emiAmount,
            BigDecimal interestComponent) {

        return emiAmount
                .subtract(interestComponent)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateRemainingPrincipal(
            BigDecimal remainingPrincipal,
            BigDecimal principalComponent) {

        BigDecimal updatedPrincipal = remainingPrincipal.subtract(principalComponent);

        if (updatedPrincipal.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO;
        }

        return updatedPrincipal.setScale(2, RoundingMode.HALF_UP);
    }

}
