package com.assignment2_haipthe190750_be.controller;

import com.assignment2_haipthe190750_be.dto.response.ApiResponse;
import com.assignment2_haipthe190750_be.dto.response.CategoryDTO;
import com.assignment2_haipthe190750_be.dto.response.NewsArticleDTO;
import com.assignment2_haipthe190750_be.service.CategoryService;
import com.assignment2_haipthe190750_be.service.NewsArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class PublicController {

    private final CategoryService categoryService;
    private final NewsArticleService articleService;

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<CategoryDTO>>> getPublicCategories() {
        List<CategoryDTO> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(ApiResponse.success(categories, "Public categories retrieved successfully", categories.size()));
    }

    @GetMapping("/articles")
    public ResponseEntity<ApiResponse<List<NewsArticleDTO>>> getPublicArticles() {
        List<NewsArticleDTO> articles = articleService.getAllArticles();
        return ResponseEntity.ok(ApiResponse.success(articles, "Public articles retrieved successfully", articles.size()));
    }

    @GetMapping("/articles/{articleID}")
    public ResponseEntity<ApiResponse<NewsArticleDTO>> getPublicArticleById(@PathVariable Integer articleID) {
        NewsArticleDTO article = articleService.getArticleById(articleID);
        articleService.incrementViewCount(articleID);
        return ResponseEntity.ok(ApiResponse.success(article, "Article retrieved successfully"));
    }
}
