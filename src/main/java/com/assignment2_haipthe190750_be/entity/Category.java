package com.assignment2_haipthe190750_be.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@Table(name = "Category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CategoryID")
    private Integer categoryID;

    @Column(name = "CategoryName")
    private String categoryName;

    @Column(name = "CategoryDesciption")
    private String categoryDesciption;

    @Column(name = "IsActive")
    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "ParentCategoryID")
    private Category parent;

    @OneToMany(mappedBy = "parent")
    private List<Category> children;
}