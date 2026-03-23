package com.assignment2_haipthe190750_be.dto.request;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class RegisterRequest {
    private String accountName;
    private String accountEmail;
    private String password;
    private Integer accountRole;
}

