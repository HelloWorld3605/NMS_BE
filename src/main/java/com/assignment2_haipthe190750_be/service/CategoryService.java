package com.assignment2_haipthe190750_be.service;

import com.assignment2_haipthe190750_be.dto.request.CreateCategoryRequest;
import com.assignment2_haipthe190750_be.dto.request.UpdateCategoryRequest;
import com.assignment2_haipthe190750_be.dto.response.CategoryDTO;

import java.util.List;

public interface CategoryService {
    List<CategoryDTO> getAllCategories();
    CategoryDTO getCategoryById(Integer categoryID);
    CategoryDTO createCategory(CreateCategoryRequest request);
    CategoryDTO updateCategory(Integer categoryID, UpdateCategoryRequest request);
    void deleteCategory(Integer categoryID);
    List<CategoryDTO> searchCategories(String keyword);
    boolean canDeleteCategory(Integer categoryID);
}

