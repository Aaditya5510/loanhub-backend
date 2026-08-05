package com.aaditya.loan_management.service.impl;


import com.aaditya.loan_management.dto.request.LoginRequest;
import com.aaditya.loan_management.dto.response.LoginResponse;
import com.aaditya.loan_management.dto.response.UserResponse;
import com.aaditya.loan_management.entity.User;
import com.aaditya.loan_management.mapper.UserMapper;
import com.aaditya.loan_management.repository.UserRepository;
import com.aaditya.loan_management.service.AuthenticationService;
import com.aaditya.loan_management.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserMapper userMapper;

    @Override
    public LoginResponse login(LoginRequest  request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(()->
                        new BadCredentialsException("Invalid email or password"));



                if (!passwordEncoder.matches(request.getPassword(), user.getPassword())){

                    System.out.println("Step 2 : Password Mismatch");

                    throw new BadCredentialsException("Invalid email or password");
                }



        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                java.util.List.of()
        );

        String token = jwtService.generateToken(userDetails);



        UserResponse userResponse = userMapper.toResponse(user);

        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .user(userResponse)
                .build();


    }




}
