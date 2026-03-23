package com.assignment2_haipthe190750_be.dto.response;

import com.assignment2_haipthe190750_be.entity.SystemAccount;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomUserDetails implements UserDetails {
    private Integer accountID;
    private String accountName;
    private String accountEmail;
    private String accountPassword;
    private Integer accountRole;

    public static CustomUserDetails fromEntity(SystemAccount account) {
        return CustomUserDetails.builder()
                .accountID(account.getAccountID())
                .accountName(account.getAccountName())
                .accountEmail(account.getAccountEmail())
                .accountPassword(account.getAccountPassword())
                .accountRole(account.getAccountRole())
                .build();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> authorities = new ArrayList<>();
        if (accountRole != null) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + accountRole));
        }
        return authorities;
    }

    @Override
    public String getPassword() {
        return accountPassword;
    }

    @Override
    public String getUsername() {
        return accountEmail;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

