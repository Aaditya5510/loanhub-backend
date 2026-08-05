package com.aaditya.loan_management.mapper;

import com.aaditya.loan_management.dto.request.RegisterRequest;
import com.aaditya.loan_management.dto.response.UserResponse;
import com.aaditya.loan_management.entity.User;
import org.springframework.stereotype.Component;



@Component
public class UserMapper {

    public User toEntity(RegisterRequest request) {
        return User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(request.getPassword())
                .phoneNumber(request.getPhoneNumber())
                .build();
    }

    public UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole())
                .isActive(user.isActive())
                .build();

    }



}
