package com.assignment2_haipthe190750_be.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class SystemAccountDTO {
    private Integer accountID;
    private String accountName;
    private String accountEmail;
    private Integer accountRole;
    private Integer articleCount;
}

