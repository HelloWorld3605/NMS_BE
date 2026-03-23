package com.assignment2_haipthe190750_be.service;

import com.assignment2_haipthe190750_be.dto.request.CreateAccountRequest;
import com.assignment2_haipthe190750_be.dto.request.UpdateAccountRequest;
import com.assignment2_haipthe190750_be.dto.response.SystemAccountDTO;

import java.util.List;

public interface AccountService {
    List<SystemAccountDTO> getAllAccounts();
    SystemAccountDTO getAccountById(Integer accountID);
    SystemAccountDTO createAccount(CreateAccountRequest request);
    SystemAccountDTO updateAccount(Integer accountID, UpdateAccountRequest request);
    void deleteAccount(Integer accountID);
    List<SystemAccountDTO> searchAccounts(String keyword);
    boolean canDeleteAccount(Integer accountID);
}

