package com.assignment2_haipthe190750_be.service.impl;

import com.assignment2_haipthe190750_be.dto.request.AuthRequest;
import com.assignment2_haipthe190750_be.dto.request.RegisterRequest;
import com.assignment2_haipthe190750_be.dto.response.AuthResponse;
import com.assignment2_haipthe190750_be.dto.response.CustomUserDetails;
import com.assignment2_haipthe190750_be.entity.SystemAccount;
import com.assignment2_haipthe190750_be.repository.SystemAccountRepository;
import com.assignment2_haipthe190750_be.security.JwtService;
import com.assignment2_haipthe190750_be.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final SystemAccountRepository accountRepository;
    private final JwtService jwtService;

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (accountRepository.existsByAccountEmail(request.getAccountEmail())) {
            return AuthResponse.builder()
                    .message("Email already registered")
                    .success(false)
                    .build();
        }

        SystemAccount account = SystemAccount.builder()
                .accountName(request.getAccountName())
                .accountEmail(request.getAccountEmail())
                .accountPassword(request.getPassword()) // Không hash mật khẩu
                .accountRole(request.getAccountRole())
                .build();

        SystemAccount savedAccount = accountRepository.save(account);

        CustomUserDetails userDetails = CustomUserDetails.fromEntity(savedAccount);
        String accessToken = jwtService.generateAccessToken(userDetails);

        return AuthResponse.builder()
                .accountID(savedAccount.getAccountID())
                .accountName(savedAccount.getAccountName())
                .accountEmail(savedAccount.getAccountEmail())
                .accountRole(savedAccount.getAccountRole())
                .accessToken(accessToken)
                .message("Registration successful")
                .success(true)
                .build();
    }

    @Override
    public AuthResponse login(AuthRequest request) {
        var account = accountRepository.findByAccountEmail(request.getEmail());

        if (account.isEmpty()) {
            return AuthResponse.builder()
                    .message("User not found")
                    .success(false)
                    .build();
        }

        SystemAccount systemAccount = account.get();

        if (!systemAccount.getAccountPassword().equals(request.getPassword())) {
            return AuthResponse.builder()
                    .message("Invalid password")
                    .success(false)
                    .build();
        }

        CustomUserDetails userDetails = CustomUserDetails.fromEntity(systemAccount);
        String accessToken = jwtService.generateAccessToken(userDetails);

        return AuthResponse.builder()
                .accountID(systemAccount.getAccountID())
                .accountName(systemAccount.getAccountName())
                .accountEmail(systemAccount.getAccountEmail())
                .accountRole(systemAccount.getAccountRole())
                .accessToken(accessToken)
                .message("Login successful")
                .success(true)
                .build();
    }
}

