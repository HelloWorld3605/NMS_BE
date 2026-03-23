package com.assignment2_haipthe190750_be.dto.request;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UpdateCategoryRequest {
    private String categoryName;
    private String categoryDescription;
}

