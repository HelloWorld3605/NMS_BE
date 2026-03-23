package com.assignment2_haipthe190750_be.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TagDTO {
    private Integer tagID;
    private String tagName;
}

