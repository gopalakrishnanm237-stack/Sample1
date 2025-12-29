package com.ets.service;

import com.ets.dto.AuthResponse;
import com.ets.dto.LoginRequest;
import com.ets.dto.RegisterRequest;
import com.ets.entity.Role;
import com.ets.entity.User;
import com.ets.exception.InvalidUserException;
import com.ets.exception.PasswordMismatchException;
import com.ets.repository.UserRepository;
import com.ets.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AuthServiceImplementation implements AuthService{

    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    JwtUtil jwtUtil;
    @Override
    public AuthResponse register(RegisterRequest request) {

        if(!request.getPassword().equals(request.getConfirmPassword())){
            throw new PasswordMismatchException("Your Password didn't match");
        }

        User user = new User();
        user.setLastName(request.getLastName());
        user.setFirstName(request.getFirstName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setCreatedAt(LocalDate.now());
        user.setRole(Role.USER);


        userRepository.save(user);

        // Generate token after saving
        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(jwtUtil.generateToken(user));
        authResponse.setTokenType("Bearer");

        return authResponse;
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail()) .orElseThrow(() -> new InvalidUserException("Invalid email or password"));;
        AuthResponse authResponse=new AuthResponse();

        if( passwordEncoder.matches(request.getPassword(),user.getPassword())){


           authResponse.setToken(jwtUtil.generateToken(user));
           authResponse.setTokenType("Bearer");
        }else {
            throw new InvalidUserException("Invalid email or password!");
        }

        return authResponse;
    }
}
