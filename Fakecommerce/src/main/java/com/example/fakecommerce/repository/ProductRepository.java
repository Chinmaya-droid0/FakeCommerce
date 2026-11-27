package com.example.fakecommerce.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.fakecommerce.schema.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String Category);

    @Query(nativeQuery = true, value = "SELECT DISTINCT category FROM products")
    List<String> findDistinctCategories();

    @Query("SELECT p FROM Product p JOIN FETCH p.category WHERE p.id = :id")
    Optional<Product> findProductWithDetailsById(@Param("id") Long id);

}

// SELECT DISTINCT p.category FROM Product p WHERE p.category IS NOT NULL @(You
// can directly write this inside the query wihtout these nativeQuery and Value)