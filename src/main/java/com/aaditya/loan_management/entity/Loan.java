package com.aaditya.loan_management.entity;

import com.aaditya.loan_management.enums.LoanStatus;
import com.aaditya.loan_management.enums.LoanType;
import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
        name="loans",
        indexes = {
                @Index(name = "idx_loan_number", columnList = "loan_number"),
                @Index(name="idx_user_id", columnList="user_id"),
                @Index(name="idx_loan_status", columnList = "loan_status")
        }

)
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Loan extends BaseEntity{

    @Column(name="loan_number", nullable=false, unique=true, length=30)
    private String loanNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=100)
    private LoanType loanType;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=100)
    private LoanStatus loanStatus;


    @Column(nullable=false, precision =12, scale=2)
    private BigDecimal paidAmount;

    @Column(nullable=false, precision = 12, scale=2)
    private BigDecimal principalAmount;

    @Column(nullable = false, precision =5, scale=2)
    private BigDecimal interestRate;

    @Column(nullable = false)
    private Integer tenureInMonths;

    @Column(nullable = false)
    private LocalDate disbursedAt;

    private LocalDate closedAt;

    @Column(nullable= false, precision=12, scale=2)
    private BigDecimal emiAmount;

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal remainingAmount;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", nullable=false)
    private User user;

    @OneToMany(
            mappedBy = "loan",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<EMI> emis = new ArrayList<>();



}
