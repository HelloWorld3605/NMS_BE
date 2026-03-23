package com.assignment2_haipthe190750_be.repository;

import com.assignment2_haipthe190750_be.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    Optional<Category> findByCategoryName(String categoryName);
    
    @Query("SELECT COUNT(na) FROM NewsArticle na WHERE na.category.categoryID = ?1")
    long countArticlesByCategory(Integer categoryID);
    
    @Query("SELECT c FROM Category c WHERE LOWER(c.categoryName) LIKE LOWER(CONCAT('%', ?1, '%'))")
    List<Category> searchByName(String keyword);
}

