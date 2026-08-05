package com.aaditya.loan_management.entity;

import com.aaditya.loan_management.enums.UserRole;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder


public class User extends BaseEntity {

    @Column(name="full_name", nullable = false, length=100)
    private String fullName;

    @Column(nullable = false, unique=true,length=100)
    private String email;

    @Column(nullable=false, length=255)
    private String password;

    @Column(name="phone_number", nullable=false, unique = true , length=15)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private UserRole role;


    @Column(name="is_active", nullable =false)
    @Builder.Default
    private boolean isActive = true;


}
