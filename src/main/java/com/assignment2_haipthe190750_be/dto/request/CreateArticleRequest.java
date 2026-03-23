package com.assignment2_haipthe190750_be.dto.request;

import lombok.*;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CreateArticleRequest {
    private String articleTitle;
    private String articleContent;
    private String articleBrief;
    private Integer categoryID;
    private List<Integer> tagIDs;
    private Integer articleStatus;
}

