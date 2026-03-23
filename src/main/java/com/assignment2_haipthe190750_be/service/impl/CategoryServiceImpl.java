package com.assignment2_haipthe190750_be.service.impl;

import com.assignment2_haipthe190750_be.dto.request.CreateCategoryRequest;
import com.assignment2_haipthe190750_be.dto.request.UpdateCategoryRequest;
import com.assignment2_haipthe190750_be.dto.response.CategoryDTO;
import com.assignment2_haipthe190750_be.entity.Category;
import com.assignment2_haipthe190750_be.repository.CategoryRepository;
import com.assignment2_haipthe190750_be.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryDTO> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public CategoryDTO getCategoryById(Integer categoryID) {
        Category category = categoryRepository.findById(categoryID)
                .orElseThrow(() -> new RuntimeException("Category not found: " + categoryID));
        return convertToDTO(category);
    }

    @Override
    public CategoryDTO createCategory(CreateCategoryRequest request) {
        Category category = Category.builder()
                .categoryName(request.getCategoryName())
                .categoryDescription(request.getCategoryDescription())
                .build();

        Category savedCategory = categoryRepository.save(category);
        return convertToDTO(savedCategory);
    }

    @Override
    public CategoryDTO updateCategory(Integer categoryID, UpdateCategoryRequest request) {
        Category category = categoryRepository.findById(categoryID)
                .orElseThrow(() -> new RuntimeException("Category not found: " + categoryID));

        category.setCategoryName(request.getCategoryName());
        category.setCategoryDescription(request.getCategoryDescription());

        Category updatedCategory = categoryRepository.save(category);
        return convertToDTO(updatedCategory);
    }

    @Override
    public void deleteCategory(Integer categoryID) {
        if (!canDeleteCategory(categoryID)) {
            throw new RuntimeException("Cannot delete category that has articles");
        }
        categoryRepository.deleteById(categoryID);
    }

    @Override
    public List<CategoryDTO> searchCategories(String keyword) {
        return categoryRepository.searchByName(keyword).stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public boolean canDeleteCategory(Integer categoryID) {
        long articleCount = categoryRepository.countArticlesByCategory(categoryID);
        return articleCount == 0;
    }

    private CategoryDTO convertToDTO(Category category) {
        return CategoryDTO.builder()
                .categoryID(category.getCategoryID())
                .categoryName(category.getCategoryName())
                .categoryDescription(category.getCategoryDescription())
                .build();
    }
}

