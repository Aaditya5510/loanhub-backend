package com.aaditya.loan_management.util;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

    @Component
    public class EmiCalculationUtil {

        private static final MathContext MATH_CONTEXT = MathContext.DECIMAL64;

        public BigDecimal calculateEmi(BigDecimal principalAmount,
                                       BigDecimal annualInterestRate,
                                       Integer tenureMonths) {

            if (principalAmount == null ||
                    annualInterestRate == null ||
                    tenureMonths == null ||
                    principalAmount.compareTo(BigDecimal.ZERO) <= 0 ||
                    annualInterestRate.compareTo(BigDecimal.ZERO) <= 0 ||
                    tenureMonths <= 0) {

                throw new IllegalArgumentException("Invalid loan details for EMI calculation.");
            }

            BigDecimal monthlyRate = annualInterestRate
                    .divide(BigDecimal.valueOf(1200), 10, RoundingMode.HALF_UP);

            double rate = monthlyRate.doubleValue();
            int months = tenureMonths;

            double power = Math.pow(1 + rate, months);

            double emi = principalAmount.doubleValue()
                    * rate
                    * power
                    / (power - 1);

            return BigDecimal.valueOf(emi)
                    .setScale(2, RoundingMode.HALF_UP);
        }
    }



