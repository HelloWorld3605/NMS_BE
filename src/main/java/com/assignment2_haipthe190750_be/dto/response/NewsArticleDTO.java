package com.assignment2_haipthe190750_be.dto.response;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class NewsArticleDTO {
    private Integer articleID;
    private String articleTitle;
    private String articleContent;
    private String articleBrief;
    private Integer categoryID;
    private String categoryName;
    private Integer createdByID;
    private String createdByName;
    private Integer updatedByID;
    private String updatedByName;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private Integer articleView;
    private Integer articleStatus;
    private List<Integer> tagIDs;
    private List<String> tagNames;
}

