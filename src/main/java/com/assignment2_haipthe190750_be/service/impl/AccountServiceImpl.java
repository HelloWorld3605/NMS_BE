package com.assignment2_haipthe190750_be.service.impl;

import com.assignment2_haipthe190750_be.dto.request.CreateAccountRequest;
import com.assignment2_haipthe190750_be.dto.request.UpdateAccountRequest;
import com.assignment2_haipthe190750_be.dto.response.SystemAccountDTO;
import com.assignment2_haipthe190750_be.entity.SystemAccount;
import com.assignment2_haipthe190750_be.repository.NewsArticleRepository;
import com.assignment2_haipthe190750_be.repository.SystemAccountRepository;
import com.assignment2_haipthe190750_be.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final SystemAccountRepository accountRepository;
    private final NewsArticleRepository articleRepository;

    @Override
    public List<SystemAccountDTO> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public SystemAccountDTO getAccountById(Integer accountID) {
        SystemAccount account = accountRepository.findById(accountID)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountID));
        return convertToDTO(account);
    }

    @Override
    public SystemAccountDTO createAccount(CreateAccountRequest request) {
        if (accountRepository.findByAccountEmail(request.getAccountEmail()).isPresent()) {
            throw new RuntimeException("Email already exists: " + request.getAccountEmail());
        }

        SystemAccount account = SystemAccount.builder()
                .accountName(request.getAccountName())
                .accountEmail(request.getAccountEmail())
                .accountPassword(request.getAccountPassword())
                .accountRole(request.getAccountRole())
                .build();

        SystemAccount savedAccount = accountRepository.save(account);
        return convertToDTO(savedAccount);
    }

    @Override
    public SystemAccountDTO updateAccount(Integer accountID, UpdateAccountRequest request) {
        SystemAccount account = accountRepository.findById(accountID)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountID));

        account.setAccountName(request.getAccountName());
        account.setAccountEmail(request.getAccountEmail());
        account.setAccountRole(request.getAccountRole());

        SystemAccount updatedAccount = accountRepository.save(account);
        return convertToDTO(updatedAccount);
    }

    @Override
    public void deleteAccount(Integer accountID) {
        if (!canDeleteAccount(accountID)) {
            throw new RuntimeException("Cannot delete account that has created articles");
        }
        accountRepository.deleteById(accountID);
    }

    @Override
    public List<SystemAccountDTO> searchAccounts(String keyword) {
        return accountRepository.findAll().stream()
                .filter(account -> account.getAccountName().toLowerCase().contains(keyword.toLowerCase()) ||
                        account.getAccountEmail().toLowerCase().contains(keyword.toLowerCase()))
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public boolean canDeleteAccount(Integer accountID) {
        long articleCount = articleRepository.countByCreatedByID(accountID);
        return articleCount == 0;
    }

    private SystemAccountDTO convertToDTO(SystemAccount account) {
        long articleCount = articleRepository.countByCreatedByID(account.getAccountID());
        return SystemAccountDTO.builder()
                .accountID(account.getAccountID())
                .accountName(account.getAccountName())
                .accountEmail(account.getAccountEmail())
                .accountRole(account.getAccountRole())
                .articleCount((int) articleCount)
                .build();
    }
}

