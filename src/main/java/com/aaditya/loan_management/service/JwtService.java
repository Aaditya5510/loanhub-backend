package com.aaditya.loan_management.service;

import com.aaditya.loan_management.entity.User;
import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {

    String generateToken(UserDetails userDetails);

    boolean isTokenValid(String token, UserDetails userDetails);

    String extractEmail(String token);


}
