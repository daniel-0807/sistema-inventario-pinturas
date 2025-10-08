package com.inventariopinturas.repository;

import com.inventariopinturas.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    
    Optional<Product> findBySku(String sku);
    
    List<Product> findByNameContainingIgnoreCase(String name);
    
    List<Product> findByCategoryId(Integer categoryId);
    
    @Query("SELECT p FROM Product p LEFT JOIN FETCH p.category ORDER BY p.name ASC")
    List<Product> findAllOrderByName();
    
    @Query("SELECT p FROM Product p LEFT JOIN FETCH p.category WHERE p.category.id = :categoryId ORDER BY p.name ASC")
    List<Product> findByCategoryIdOrderByName(@Param("categoryId") Integer categoryId);
    
    @Query("SELECT p FROM Product p LEFT JOIN FETCH p.category WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%')) ORDER BY p.name ASC")
    List<Product> findByNameContainingIgnoreCaseWithCategory(@Param("name") String name);
    
    @Query("SELECT p FROM Product p LEFT JOIN FETCH p.category WHERE p.stock <= p.reorderPoint ORDER BY p.name ASC")
    List<Product> findLowStockProductsWithCategory();
    
    boolean existsBySku(String sku);
    
    boolean existsByName(String name);
    
    @Query("SELECT COUNT(p) FROM Product p WHERE p.stock > :minStock")
    long countProductsWithStockGreaterThan(@Param("minStock") BigDecimal minStock);
}