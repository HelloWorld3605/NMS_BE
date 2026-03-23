package com.assignment2_haipthe190750_be.service;

import com.assignment2_haipthe190750_be.dto.request.CreateArticleRequest;
import com.assignment2_haipthe190750_be.dto.request.UpdateArticleRequest;
import com.assignment2_haipthe190750_be.dto.response.NewsArticleDTO;

import java.util.List;

public interface NewsArticleService {
    List<NewsArticleDTO> getAllArticles();
    NewsArticleDTO getArticleById(Integer articleID);
    NewsArticleDTO createArticle(CreateArticleRequest request, Integer authorID);
    NewsArticleDTO updateArticle(Integer articleID, UpdateArticleRequest request, Integer userID);
    void deleteArticle(Integer articleID, Integer userID);
    List<NewsArticleDTO> getArticlesByAuthor(Integer authorID);
    List<NewsArticleDTO> searchArticles(String keyword);
    List<NewsArticleDTO> searchArticlesByCategory(String keyword, Integer categoryID);
    void incrementViewCount(Integer articleID);
}

