package com.aaditya.loan_management.dto.response;

import com.aaditya.loan_management.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private long id;

    private String fullName;
    private String email;
    private String phoneNumber;
    private UserRole role;
    private boolean isActive;

}
