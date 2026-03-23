package com.assignment2_haipthe190750_be.dto.request;

import lombok.*;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UpdateArticleRequest {
    private String newsTitle;
    private String newsContent;
    private String headline;
    private Integer categoryID;
    private List<Integer> tagIDs;
}


