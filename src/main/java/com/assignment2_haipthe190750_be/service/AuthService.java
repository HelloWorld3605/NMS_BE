package com.assignment2_haipthe190750_be.service;

import com.assignment2_haipthe190750_be.dto.request.AuthRequest;
import com.assignment2_haipthe190750_be.dto.request.RegisterRequest;
import com.assignment2_haipthe190750_be.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(AuthRequest request);
}

