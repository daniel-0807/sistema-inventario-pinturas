package com.inventariopinturas.service;

import com.inventariopinturas.model.Product;
import com.inventariopinturas.repository.ProductRepository;
import com.inventariopinturas.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    public Product saveProduct(Product product) {
        // Validar que no exista un producto con el mismo SKU
        if (product.getSku() != null && productRepository.existsBySku(product.getSku())) {
            throw new RuntimeException("Ya existe un producto con el SKU: " + product.getSku());
        }
        
        // Validar que la categoría existe si se especifica
        if (product.getCategory() != null && product.getCategory().getId() != null) {
            if (!categoryRepository.existsById(product.getCategory().getId())) {
                throw new RuntimeException("La categoría especificada no existe");
            }
        }
        
        return productRepository.save(product);
    }
    
    public Optional<Product> findById(Integer id) {
        return productRepository.findById(id);
    }
    
    public Optional<Product> findBySku(String sku) {
        return productRepository.findBySku(sku);
    }
    
    public List<Product> findAll() {
        return productRepository.findAllOrderByName();
    }
    
    public List<Product> findByNameContaining(String name) {
        return productRepository.findByNameContainingIgnoreCaseWithCategory(name);
    }
    
    public List<Product> findByCategory(Integer categoryId) {
        return productRepository.findByCategoryIdOrderByName(categoryId);
    }
    
    public List<Product> findLowStockProducts() {
        return productRepository.findLowStockProductsWithCategory();
    }
    
    public Product updateProduct(Integer id, Product productDetails) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
        
        // Validar SKU único si se está cambiando
        if (productDetails.getSku() != null && 
            !productDetails.getSku().equals(product.getSku()) && 
            productRepository.existsBySku(productDetails.getSku())) {
            throw new RuntimeException("Ya existe un producto con el SKU: " + productDetails.getSku());
        }
        
        // Actualizar campos
        if (productDetails.getSku() != null) {
            product.setSku(productDetails.getSku());
        }
        if (productDetails.getName() != null) {
            product.setName(productDetails.getName());
        }
        if (productDetails.getDescription() != null) {
            product.setDescription(productDetails.getDescription());
        }
        if (productDetails.getCategory() != null) {
            product.setCategory(productDetails.getCategory());
        }
        if (productDetails.getUnit() != null) {
            product.setUnit(productDetails.getUnit());
        }
        if (productDetails.getCostPrice() != null) {
            product.setCostPrice(productDetails.getCostPrice());
        }
        if (productDetails.getSalePrice() != null) {
            product.setSalePrice(productDetails.getSalePrice());
        }
        if (productDetails.getStock() != null) {
            product.setStock(productDetails.getStock());
        }
        if (productDetails.getReorderPoint() != null) {
            product.setReorderPoint(productDetails.getReorderPoint());
        }
        
        return productRepository.save(product);
    }
    
    public void deleteProduct(Integer id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado con ID: " + id);
        }
        productRepository.deleteById(id);
    }
    
    public boolean existsBySku(String sku) {
        return productRepository.existsBySku(sku);
    }
    
    public boolean existsByName(String name) {
        return productRepository.existsByName(name);
    }
}