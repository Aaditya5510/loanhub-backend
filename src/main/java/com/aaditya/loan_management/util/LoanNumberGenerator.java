package com.aaditya.loan_management.util;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

    @Component
    public class LoanNumberGenerator {

        private static final DateTimeFormatter DATE_FORMATTER =
                DateTimeFormatter.ofPattern("yyyyMMdd");

        public String generateLoanNumber() {

            String date = LocalDate.now().format(DATE_FORMATTER);

            String uniquePart = UUID.randomUUID()
                    .toString()
                    .replace("-", "")
                    .substring(0, 6)
                    .toUpperCase();

            return "LH-" + date + "-" + uniquePart;
        }
    }


