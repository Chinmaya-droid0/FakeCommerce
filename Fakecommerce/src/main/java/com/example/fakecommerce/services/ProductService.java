package com.example.fakecommerce.services;

import java.util.List;
import com.example.fakecommerce.schema.Category;

import org.springframework.stereotype.Service;

import com.example.fakecommerce.dtos.CreateProductRequestDto;
import com.example.fakecommerce.repository.ProductRepository;
import com.example.fakecommerce.schema.Product;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product createProduct(CreateProductRequestDto requestDto) {
        if (requestDto.getCategoryId() == null) {
            throw new IllegalArgumentException("Category ID must not be null");
        }
        Category category = categoryService.getCategoryById(requestDto.getCategoryId());
        Product newProduct = Product.builder()
                .title(requestDto.getTitle())
                .description(requestDto.getDescription())
                .image(requestDto.getImages())
                .price(requestDto.getPrice())
                .category(category)
                .rating(requestDto.getRating())
                .build();

        return productRepository.save(newProduct);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found");
        }
        productRepository.deleteById(id);
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<String> getAllCategories() {
        return productRepository.findDistinctCategories();
    }

}
