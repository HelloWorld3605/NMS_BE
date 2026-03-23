package com.assignment2_haipthe190750_be.repository;

import com.assignment2_haipthe190750_be.entity.SystemAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SystemAccountRepository extends JpaRepository<SystemAccount, Integer> {
    Optional<SystemAccount> findByAccountEmail(String accountEmail);
    boolean existsByAccountEmail(String accountEmail);
}

