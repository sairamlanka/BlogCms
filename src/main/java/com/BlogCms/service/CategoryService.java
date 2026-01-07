package com.BlogCms.service;

import java.util.List;

import com.BlogCms.dto.request.CategoryUpdateRequest;
import com.BlogCms.dto.response.CategoryResponse;

public interface CategoryService {

    CategoryResponse createCategory(String name, String description);

    CategoryResponse getCategoryById(Long categoryId);

    List<CategoryResponse> getAllCategories();
    
    CategoryResponse updateCategory(Long id, CategoryUpdateRequest request);
    
    void deleteCategory(Long id);
}
