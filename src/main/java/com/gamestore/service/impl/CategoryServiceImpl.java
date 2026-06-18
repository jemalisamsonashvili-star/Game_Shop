package com.gamestore.service.impl;

import com.gamestore.dto.request.CreateCategoryRequest;
import com.gamestore.dto.response.CategoryResponse;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.entity.Category;
import com.gamestore.exception.DuplicateResourceException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.CategoryMapper;
import com.gamestore.mapper.GameMapper;
import com.gamestore.repository.CategoryRepository;
import com.gamestore.repository.GameRepository;
import com.gamestore.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final GameRepository gameRepository;
    private final CategoryMapper categoryMapper;
    private final GameMapper gameMapper;

    @Override
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponse getCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", id));
        return categoryMapper.toResponse(category);
    }

    @Override
    public PagedResponse<GameResponse> getGamesByCategory(Long id, Pageable pageable) {
        return PagedResponse.of(gameRepository.findByCategoryId(id, pageable).map(gameMapper::toResponse));
    }

    @Override
    @Transactional
    public CategoryResponse createCategory(CreateCategoryRequest request) {
        if (categoryRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Category name already exists");
        }
        Category category = Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
        
        if (request.getParentId() != null) {
            category.setParent(categoryRepository.findById(request.getParentId()).orElse(null));
        }

        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public CategoryResponse updateCategory(Long id, CreateCategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", id));

        if (!category.getName().equals(request.getName()) && categoryRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Category name already exists");
        }

        category.setName(request.getName());
        category.setDescription(request.getDescription());
        if (request.getParentId() != null) {
            category.setParent(categoryRepository.findById(request.getParentId()).orElse(null));
        } else {
            category.setParent(null);
        }

        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category", id);
        }
        categoryRepository.deleteById(id);
    }
}
