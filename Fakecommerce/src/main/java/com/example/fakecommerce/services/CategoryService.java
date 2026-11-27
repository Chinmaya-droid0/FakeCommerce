package com.example.fakecommerce.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.fakecommerce.dtos.CreateCategoryRequestDto;
import com.example.fakecommerce.repository.CategoryRepository;
import com.example.fakecommerce.schema.Category;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category createCategory(CreateCategoryRequestDto requestDto) {

        Category newCategory = Category.builder()
                .name(requestDto.getName())
                .build();

        return categoryRepository.save(newCategory);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public void deleteCategoryById(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Category not found");
        }
        categoryRepository.deleteById(id);
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

}
