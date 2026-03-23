package com.assignment2_haipthe190750_be.controller;

import com.assignment2_haipthe190750_be.dto.request.CreateArticleRequest;
import com.assignment2_haipthe190750_be.dto.request.UpdateArticleRequest;
import com.assignment2_haipthe190750_be.dto.response.ApiResponse;
import com.assignment2_haipthe190750_be.dto.response.NewsArticleDTO;
import com.assignment2_haipthe190750_be.dto.response.CustomUserDetails;
import com.assignment2_haipthe190750_be.service.NewsArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff/articles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class NewsArticleController {
    private final NewsArticleService articleService;

    @GetMapping
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<List<NewsArticleDTO>>> getAllArticles() {
        List<NewsArticleDTO> articles = articleService.getAllArticles();
        return ResponseEntity.ok(ApiResponse.success(articles, "Articles retrieved successfully", articles.size()));
    }

    @GetMapping("/{articleID}")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<NewsArticleDTO>> getArticleById(@PathVariable Integer articleID) {
        NewsArticleDTO article = articleService.getArticleById(articleID);
        articleService.incrementViewCount(articleID);
        return ResponseEntity.ok(ApiResponse.success(article, "Article retrieved successfully"));
    }

    @PostMapping
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<NewsArticleDTO>> createArticle(
            @RequestBody CreateArticleRequest request,
            Authentication authentication) {
        try {
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            NewsArticleDTO article = articleService.createArticle(request, userDetails.getAccountID());
            return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(article, "Article created successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{articleID}")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<NewsArticleDTO>> updateArticle(
            @PathVariable Integer articleID,
            @RequestBody UpdateArticleRequest request,
            Authentication authentication) {
        try {
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            NewsArticleDTO article = articleService.updateArticle(articleID, request, userDetails.getAccountID());
            return ResponseEntity.ok(ApiResponse.success(article, "Article updated successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{articleID}")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<Void>> deleteArticle(
            @PathVariable Integer articleID,
            Authentication authentication) {
        try {
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            articleService.deleteArticle(articleID, userDetails.getAccountID());
            return ResponseEntity.ok(ApiResponse.success(null, "Article deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/author/{authorID}")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<List<NewsArticleDTO>>> getArticlesByAuthor(@PathVariable Integer authorID) {
        List<NewsArticleDTO> articles = articleService.getArticlesByAuthor(authorID);
        return ResponseEntity.ok(ApiResponse.success(articles, "Author articles retrieved successfully", articles.size()));
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<List<NewsArticleDTO>>> searchArticles(
            @RequestParam String keyword) {
        List<NewsArticleDTO> articles = articleService.searchArticles(keyword);
        return ResponseEntity.ok(ApiResponse.success(articles, "Articles found", articles.size()));
    }

    @GetMapping("/search/category")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<List<NewsArticleDTO>>> searchArticlesByCategory(
            @RequestParam String keyword,
            @RequestParam Integer categoryID) {
        List<NewsArticleDTO> articles = articleService.searchArticlesByCategory(keyword, categoryID);
        return ResponseEntity.ok(ApiResponse.success(articles, "Articles found", articles.size()));
    }
}

