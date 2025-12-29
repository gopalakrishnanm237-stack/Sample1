package com.ets.service;

import com.ets.dto.AuthResponse;
import com.ets.dto.LoginRequest;
import com.ets.dto.RegisterRequest;
import com.ets.entity.User;

public interface AuthService {
   public AuthResponse register(RegisterRequest request);
   public AuthResponse login(LoginRequest request);
}
