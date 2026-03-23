package com.assignment2_haipthe190750_be.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "NewsArticle")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewsArticle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "NewsArticleID")
    private Integer newsArticleID;

    @Column(name = "NewsTitle")
    private String newsTitle;

    @Column(name = "Headline")
    private String headline;

    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;

    @Column(name = "NewsContent", columnDefinition = "nvarchar(4000)")
    private String newsContent;

    @Column(name = "NewsSource")
    private String newsSource;

    @Column(name = "NewsStatus")
    private Boolean newsStatus;

    @Column(name = "ModifiedDate")
    private LocalDateTime modifiedDate;

    @ManyToOne
    @JoinColumn(name = "CategoryID")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "CreatedByID")
    private SystemAccount createdBy;

    @ManyToOne
    @JoinColumn(name = "UpdatedByID")
    private SystemAccount updatedBy;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "NewsTag",
            joinColumns = @JoinColumn(name = "NewsArticleID"),
            inverseJoinColumns = @JoinColumn(name = "TagID")
    )
    private List<Tag> tags;
}
