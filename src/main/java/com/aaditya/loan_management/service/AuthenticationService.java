package com.aaditya.loan_management.service;

import com.aaditya.loan_management.dto.request.LoginRequest;
import com.aaditya.loan_management.dto.response.LoginResponse;

public interface AuthenticationService {

    LoginResponse login(LoginRequest request);

}
