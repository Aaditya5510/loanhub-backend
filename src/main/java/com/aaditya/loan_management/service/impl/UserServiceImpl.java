package com.aaditya.loan_management.service.impl;

import com.aaditya.loan_management.dto.request.RegisterRequest;
import com.aaditya.loan_management.dto.response.UserResponse;
import com.aaditya.loan_management.entity.User;
import com.aaditya.loan_management.enums.UserRole;
import com.aaditya.loan_management.exception.ResourceNotFoundException;
import com.aaditya.loan_management.mapper.UserMapper;
import com.aaditya.loan_management.repository.UserRepository;
import com.aaditya.loan_management.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.aaditya.loan_management.dto.request.UpdateUserRequest;
import com.aaditya.loan_management.dto.request.ChangePasswordRequest;
import com.aaditya.loan_management.exception.ConflictException;
import com.aaditya.loan_management.exception.BadRequestException;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    // yeh class PasswordEncoderConfig bnane ke baad aayi h
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse registerUser(RegisterRequest request){

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email already registered.");
        }

        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new ConflictException("Phone number already registered.");
        }

        User user = userMapper.toEntity(request);

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(UserRole.USER);

        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);


    }

    @Override
    public UserResponse getCurrentUser() {

        User user = getAuthenticatedUser();

        return userMapper.toResponse(user);

        // yaha par maine code ko reusable karne ke liyea new methods bnaye h aur code redundacny prevent karne ki kosish kari h

       /* Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found."));

        return userMapper.toResponse(user);


        */
    }

    @Override
    public UserResponse updateProfile(UpdateUserRequest request) {

        User user = getAuthenticatedUser();

        if (!user.getPhoneNumber().equals(request.getPhoneNumber())
                && userRepository.existsByPhoneNumber(request.getPhoneNumber())) {

            throw new ConflictException("Phone number already registered.");
        }

        // yaha par bhi loan module ko clean rakhne ke liyea isse replace kar rhe h upar k ek line of code se

      /*  Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found."));

       */

        user.setFullName(request.getFullName());
        user.setPhoneNumber(request.getPhoneNumber());

        User updatedUser = userRepository.save(user);

        return userMapper.toResponse(updatedUser);
    }

    @Override
    public UserResponse changePassword(ChangePasswordRequest request) {

        User user = getAuthenticatedUser();

        // yaha par bhi same code refactor due to loan module

       /* Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found."));

        */

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new BadCredentialsException("Current password is incorrect.");
        }

        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new BadRequestException(
                    "New password and confirm password do not match.");
        }

        if (passwordEncoder.matches(
                request.getNewPassword(),
                user.getPassword())) {

            throw new BadRequestException(
                    "New password cannot be the same as the current password.");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));

        User updatedUser = userRepository.save(user);

        return userMapper.toResponse(updatedUser);
    }

    @Override
    public User getAuthenticatedUser() {

        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found."));
    }


}
