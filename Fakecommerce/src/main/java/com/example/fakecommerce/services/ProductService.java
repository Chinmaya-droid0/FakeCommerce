package com.example.fakecommerce.services;

import java.util.List;
import java.util.stream.Collectors;

import com.example.fakecommerce.schema.Category;

import org.springframework.stereotype.Service;

import com.example.fakecommerce.dtos.CreateProductRequestDto;
import com.example.fakecommerce.dtos.GetProductResponseDto;
import com.example.fakecommerce.dtos.GetProductWithDetailResponseDto;
import com.example.fakecommerce.repository.ProductRepository;
import com.example.fakecommerce.schema.Product;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    private final CategoryService categoryService;

    public List<GetProductResponseDto> getAllProducts() {
        List<Product> products = productRepository.findAll();

        return products.stream()
                .map(product -> GetProductResponseDto.builder()
                        .id(product.getId())
                        .title(product.getTitle())
                        .description(product.getDescription())
                        .price(product.getPrice())
                        .image(product.getImage())
                        .rating(product.getRating())
                        .build())
                .collect(Collectors.toList());
    }

    public GetProductResponseDto getProductById(Long id) {
        return productRepository.findById(id)
                .map(product -> GetProductResponseDto.builder()
                        .id(product.getId())
                        .title(product.getTitle())
                        .description(product.getDescription())
                        .price(product.getPrice())
                        .image(product.getImage())
                        .rating(product.getRating())
                        .build())
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public GetProductWithDetailResponseDto getProductWithDetailsById(Long id) {
        Product product = productRepository.findProductWithDetailsById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return GetProductWithDetailResponseDto.builder()
                .id(product.getId())
                .title(product.getTitle())
                .description(product.getDescription())
                .price(product.getPrice())
                .category(product.getCategory().getName())
                .image(product.getImage())
                .rating(product.getRating())
                .build();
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
