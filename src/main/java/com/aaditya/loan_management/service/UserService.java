package com.aaditya.loan_management.service;

import com.aaditya.loan_management.dto.request.ChangePasswordRequest;
import com.aaditya.loan_management.dto.request.RegisterRequest;
import com.aaditya.loan_management.dto.request.UpdateUserRequest;
import com.aaditya.loan_management.dto.response.UserResponse;
import com.aaditya.loan_management.entity.User;

public interface UserService {

    UserResponse registerUser(RegisterRequest request);

    UserResponse getCurrentUser();

    UserResponse updateProfile(UpdateUserRequest request);

    UserResponse changePassword(ChangePasswordRequest request);

    User getAuthenticatedUser();




}
