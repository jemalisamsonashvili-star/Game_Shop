package com.gamestore.service;

import com.gamestore.dto.request.CreateCategoryRequest;
import com.gamestore.dto.response.CategoryResponse;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {
    List<CategoryResponse> getAllCategories();
    CategoryResponse getCategory(Long id);
    PagedResponse<GameResponse> getGamesByCategory(Long id, Pageable pageable);
    CategoryResponse createCategory(CreateCategoryRequest request);
    CategoryResponse updateCategory(Long id, CreateCategoryRequest request);
    void deleteCategory(Long id);
}
