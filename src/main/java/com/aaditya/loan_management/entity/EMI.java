package com.aaditya.loan_management.entity;

import com.aaditya.loan_management.enums.EMIStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.OneToOne;

import java.math.BigDecimal;
import java.time.LocalDate;

    @Entity
    @Table(name = "emis")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class EMI extends BaseEntity {

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "loan_id", nullable = false)
        private Loan loan;

        @Column(nullable = false)
        private Integer emiNumber;

        @Column(nullable = false)
        private LocalDate dueDate;

        @Column(nullable = false, precision = 12, scale = 2)
        private BigDecimal emiAmount;

        @Column(nullable = false, precision = 12, scale = 2)
        private BigDecimal principalComponent;

        @Column(nullable = false, precision = 12, scale = 2)
        private BigDecimal interestComponent;

        @Column(nullable = false, precision = 12, scale = 2)
        private BigDecimal remainingPrincipal;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private EMIStatus emiStatus;

        @OneToOne(
                mappedBy = "emi",
                cascade = CascadeType.ALL,
                orphanRemoval = true
        )
        private Payment payment;

    }

