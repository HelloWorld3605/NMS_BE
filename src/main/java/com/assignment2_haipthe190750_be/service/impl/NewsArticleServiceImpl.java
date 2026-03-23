package com.assignment2_haipthe190750_be.service.impl;

import com.assignment2_haipthe190750_be.dto.request.CreateArticleRequest;
import com.assignment2_haipthe190750_be.dto.request.UpdateArticleRequest;
import com.assignment2_haipthe190750_be.dto.response.NewsArticleDTO;
import com.assignment2_haipthe190750_be.entity.NewsArticle;
import com.assignment2_haipthe190750_be.entity.SystemAccount;
import com.assignment2_haipthe190750_be.entity.Category;
import com.assignment2_haipthe190750_be.entity.Tag;
import com.assignment2_haipthe190750_be.repository.NewsArticleRepository;
import com.assignment2_haipthe190750_be.repository.SystemAccountRepository;
import com.assignment2_haipthe190750_be.repository.CategoryRepository;
import com.assignment2_haipthe190750_be.repository.TagRepository;
import com.assignment2_haipthe190750_be.service.NewsArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NewsArticleServiceImpl implements NewsArticleService {
    private final NewsArticleRepository articleRepository;
    private final SystemAccountRepository accountRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;

    @Override
    public List<NewsArticleDTO> getAllArticles() {
        return articleRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public NewsArticleDTO getArticleById(Integer articleID) {
        NewsArticle article = articleRepository.findById(articleID)
                .orElseThrow(() -> new RuntimeException("Article not found: " + articleID));
        return convertToDTO(article);
    }

    @Override
    public NewsArticleDTO createArticle(CreateArticleRequest request, Integer authorID) {
        SystemAccount author = accountRepository.findById(authorID)
                .orElseThrow(() -> new RuntimeException("Author not found: " + authorID));

        Category category = categoryRepository.findById(request.getCategoryID())
                .orElseThrow(() -> new RuntimeException("Category not found: " + request.getCategoryID()));

        NewsArticle article = NewsArticle.builder()
                .articleTitle(request.getArticleTitle())
                .articleContent(request.getArticleContent())
                .articleBrief(request.getArticleBrief())
                .category(category)
                .createdBy(author)
                .updatedBy(author)
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .articleView(0)
                .articleStatus(request.getArticleStatus() != null ? request.getArticleStatus() : 0)
                .build();

        if (request.getTagIDs() != null && !request.getTagIDs().isEmpty()) {
            List<Tag> tags = tagRepository.findAllById(request.getTagIDs());
            article.setTags(tags);
        }

        NewsArticle savedArticle = articleRepository.save(article);
        return convertToDTO(savedArticle);
    }

    @Override
    public NewsArticleDTO updateArticle(Integer articleID, UpdateArticleRequest request, Integer userID) {
        NewsArticle article = articleRepository.findById(articleID)
                .orElseThrow(() -> new RuntimeException("Article not found: " + articleID));

        SystemAccount updater = accountRepository.findById(userID)
                .orElseThrow(() -> new RuntimeException("User not found: " + userID));

        Category category = categoryRepository.findById(request.getCategoryID())
                .orElseThrow(() -> new RuntimeException("Category not found: " + request.getCategoryID()));

        article.setArticleTitle(request.getArticleTitle());
        article.setArticleContent(request.getArticleContent());
        article.setArticleBrief(request.getArticleBrief());
        article.setCategory(category);
        article.setUpdatedBy(updater);
        article.setUpdatedDate(LocalDateTime.now());
        article.setArticleStatus(request.getArticleStatus() != null ? request.getArticleStatus() : 0);

        if (request.getTagIDs() != null && !request.getTagIDs().isEmpty()) {
            List<Tag> tags = tagRepository.findAllById(request.getTagIDs());
            article.setTags(tags);
        } else {
            article.setTags(List.of());
        }

        NewsArticle updatedArticle = articleRepository.save(article);
        return convertToDTO(updatedArticle);
    }

    @Override
    public void deleteArticle(Integer articleID, Integer userID) {
        NewsArticle article = articleRepository.findById(articleID)
                .orElseThrow(() -> new RuntimeException("Article not found: " + articleID));

        articleRepository.delete(article);
    }

    @Override
    public List<NewsArticleDTO> getArticlesByAuthor(Integer authorID) {
        return articleRepository.findByCreatedByID(authorID).stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public List<NewsArticleDTO> searchArticles(String keyword) {
        return articleRepository.searchByKeyword(keyword).stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public List<NewsArticleDTO> searchArticlesByCategory(String keyword, Integer categoryID) {
        return articleRepository.searchByCategoryAndKeyword(keyword, categoryID).stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public void incrementViewCount(Integer articleID) {
        NewsArticle article = articleRepository.findById(articleID)
                .orElseThrow(() -> new RuntimeException("Article not found: " + articleID));
        article.setArticleView(article.getArticleView() + 1);
        articleRepository.save(article);
    }

    private NewsArticleDTO convertToDTO(NewsArticle article) {
        List<Integer> tagIDs = article.getTags() != null ? 
                article.getTags().stream().map(Tag::getTagID).collect(Collectors.toList()) : List.of();
        List<String> tagNames = article.getTags() != null ? 
                article.getTags().stream().map(Tag::getTagName).collect(Collectors.toList()) : List.of();

        return NewsArticleDTO.builder()
                .articleID(article.getArticleID())
                .articleTitle(article.getArticleTitle())
                .articleContent(article.getArticleContent())
                .articleBrief(article.getArticleBrief())
                .categoryID(article.getCategory().getCategoryID())
                .categoryName(article.getCategory().getCategoryName())
                .createdByID(article.getCreatedBy().getAccountID())
                .createdByName(article.getCreatedBy().getAccountName())
                .updatedByID(article.getUpdatedBy().getAccountID())
                .updatedByName(article.getUpdatedBy().getAccountName())
                .createdDate(article.getCreatedDate())
                .updatedDate(article.getUpdatedDate())
                .articleView(article.getArticleView())
                .articleStatus(article.getArticleStatus())
                .tagIDs(tagIDs)
                .tagNames(tagNames)
                .build();
    }
}

