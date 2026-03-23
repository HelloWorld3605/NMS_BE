package com.assignment2_haipthe190750_be.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CategoryDTO {
    private Integer categoryID;
    private String categoryName;
    private String categoryDescription;
}

