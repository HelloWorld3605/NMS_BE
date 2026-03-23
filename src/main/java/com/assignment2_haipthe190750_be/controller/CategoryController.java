package com.assignment2_haipthe190750_be.controller;

import com.assignment2_haipthe190750_be.dto.request.CreateCategoryRequest;
import com.assignment2_haipthe190750_be.dto.request.UpdateCategoryRequest;
import com.assignment2_haipthe190750_be.dto.response.ApiResponse;
import com.assignment2_haipthe190750_be.dto.response.CategoryDTO;
import com.assignment2_haipthe190750_be.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<List<CategoryDTO>>> getAllCategories() {
        List<CategoryDTO> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(ApiResponse.success(categories, "Categories retrieved successfully", categories.size()));
    }

    @GetMapping("/{categoryID}")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<CategoryDTO>> getCategoryById(@PathVariable Integer categoryID) {
        CategoryDTO category = categoryService.getCategoryById(categoryID);
        return ResponseEntity.ok(ApiResponse.success(category, "Category retrieved successfully"));
    }

    @PostMapping
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<CategoryDTO>> createCategory(@RequestBody CreateCategoryRequest request) {
        try {
            CategoryDTO category = categoryService.createCategory(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(category, "Category created successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{categoryID}")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<CategoryDTO>> updateCategory(
            @PathVariable Integer categoryID,
            @RequestBody UpdateCategoryRequest request) {
        try {
            CategoryDTO category = categoryService.updateCategory(categoryID, request);
            return ResponseEntity.ok(ApiResponse.success(category, "Category updated successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{categoryID}")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable Integer categoryID) {
        try {
            categoryService.deleteCategory(categoryID);
            return ResponseEntity.ok(ApiResponse.success(null, "Category deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<List<CategoryDTO>>> searchCategories(
            @RequestParam String keyword) {
        List<CategoryDTO> categories = categoryService.searchCategories(keyword);
        return ResponseEntity.ok(ApiResponse.success(categories, "Categories found", categories.size()));
    }

    @GetMapping("/{categoryID}/can-delete")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<Boolean>> canDeleteCategory(@PathVariable Integer categoryID) {
        boolean canDelete = categoryService.canDeleteCategory(categoryID);
        return ResponseEntity.ok(ApiResponse.success(canDelete, "Category deletion status retrieved"));
    }
}

