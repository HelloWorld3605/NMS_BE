package com.assignment2_haipthe190750_be.repository;

import com.assignment2_haipthe190750_be.entity.NewsArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NewsArticleRepository extends JpaRepository<NewsArticle, Integer> {
    
    @Query("SELECT na FROM NewsArticle na WHERE na.createdBy.accountID = ?1 ORDER BY na.createdDate DESC")
    List<NewsArticle> findByCreatedByID(Integer accountID);
    
    @Query("SELECT na FROM NewsArticle na WHERE na.category.categoryID = ?1")
    List<NewsArticle> findByCategory(Integer categoryID);
    
    @Query("SELECT COUNT(na) FROM NewsArticle na WHERE na.createdBy.accountID = ?1")
    long countByCreatedByID(Integer accountID);
    
    @Query("SELECT na FROM NewsArticle na WHERE " +
           "LOWER(na.newsTitle) LIKE LOWER(CONCAT('%', ?1, '%')) OR " +
           "LOWER(na.newsContent) LIKE LOWER(CONCAT('%', ?1, '%'))")
    List<NewsArticle> searchByKeyword(String keyword);
    
    @Query("SELECT na FROM NewsArticle na WHERE " +
           "LOWER(na.newsTitle) LIKE LOWER(CONCAT('%', ?1, '%')) AND " +
           "na.category.categoryID = ?2")
    List<NewsArticle> searchByCategoryAndKeyword(String keyword, Integer categoryID);
}


