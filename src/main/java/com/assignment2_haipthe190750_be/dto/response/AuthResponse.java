package com.assignment2_haipthe190750_be.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AuthResponse {
    private Integer accountID;
    private String accountName;
    private String accountEmail;
    private Integer accountRole;
    private String accessToken;
    private String message;
    private boolean success;
}

