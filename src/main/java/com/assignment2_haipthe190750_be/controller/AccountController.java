package com.assignment2_haipthe190750_be.controller;

import com.assignment2_haipthe190750_be.dto.request.CreateAccountRequest;
import com.assignment2_haipthe190750_be.dto.request.UpdateAccountRequest;
import com.assignment2_haipthe190750_be.dto.response.ApiResponse;
import com.assignment2_haipthe190750_be.dto.response.SystemAccountDTO;
import com.assignment2_haipthe190750_be.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/accounts")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class AccountController {
    private final AccountService accountService;

    @GetMapping
    @PreAuthorize("hasRole('1')")
    public ResponseEntity<ApiResponse<List<SystemAccountDTO>>> getAllAccounts() {
        List<SystemAccountDTO> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(ApiResponse.success(accounts, "Accounts retrieved successfully", accounts.size()));
    }

    @GetMapping("/{accountID}")
    @PreAuthorize("hasRole('1')")
    public ResponseEntity<ApiResponse<SystemAccountDTO>> getAccountById(@PathVariable Integer accountID) {
        SystemAccountDTO account = accountService.getAccountById(accountID);
        return ResponseEntity.ok(ApiResponse.success(account, "Account retrieved successfully"));
    }

    @PostMapping
    @PreAuthorize("hasRole('1')")
    public ResponseEntity<ApiResponse<SystemAccountDTO>> createAccount(@RequestBody CreateAccountRequest request) {
        try {
            SystemAccountDTO account = accountService.createAccount(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(account, "Account created successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{accountID}")
    @PreAuthorize("hasRole('1')")
    public ResponseEntity<ApiResponse<SystemAccountDTO>> updateAccount(
            @PathVariable Integer accountID,
            @RequestBody UpdateAccountRequest request) {
        try {
            SystemAccountDTO account = accountService.updateAccount(accountID, request);
            return ResponseEntity.ok(ApiResponse.success(account, "Account updated successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{accountID}")
    @PreAuthorize("hasRole('1')")
    public ResponseEntity<ApiResponse<Void>> deleteAccount(@PathVariable Integer accountID) {
        try {
            accountService.deleteAccount(accountID);
            return ResponseEntity.ok(ApiResponse.success(null, "Account deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('1')")
    public ResponseEntity<ApiResponse<List<SystemAccountDTO>>> searchAccounts(
            @RequestParam String keyword) {
        List<SystemAccountDTO> accounts = accountService.searchAccounts(keyword);
        return ResponseEntity.ok(ApiResponse.success(accounts, "Accounts found", accounts.size()));
    }

    @GetMapping("/{accountID}/can-delete")
    @PreAuthorize("hasRole('1')")
    public ResponseEntity<ApiResponse<Boolean>> canDeleteAccount(@PathVariable Integer accountID) {
        boolean canDelete = accountService.canDeleteAccount(accountID);
        return ResponseEntity.ok(ApiResponse.success(canDelete, "Account deletion status retrieved"));
    }
}

