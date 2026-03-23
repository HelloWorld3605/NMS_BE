package com.assignment2_haipthe190750_be.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "SystemAccount")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystemAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AccountID")
    private Integer accountID;

    @Column(name = "AccountName")
    private String accountName;

    @Column(name = "AccountEmail")
    private String accountEmail;

    @Column(name = "AccountRole")
    private Integer accountRole;

    @Column(name = "AccountPassword")
    private String accountPassword;

    @OneToMany(mappedBy = "createdBy")
    private List<NewsArticle> createdArticles;

    @OneToMany(mappedBy = "updatedBy")
    private List<NewsArticle> updatedArticles;
}