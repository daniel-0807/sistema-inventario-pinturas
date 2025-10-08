package com.inventariopinturas.controller;

import com.inventariopinturas.model.Product;
import com.inventariopinturas.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ProductController {
    
    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);
    
    @Autowired
    private DataSource dataSource;
    
    @Autowired
    private ProductService productService;
    
    // ===== ENDPOINTS DE PRUEBA =====
    
    @GetMapping("/test-connection")
    public ResponseEntity<Map<String, String>> testDatabaseConnection() {
        Map<String, String> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            if (connection != null && !connection.isClosed()) {
                response.put("status", "SUCCESS");
                response.put("message", "Conexión a la base de datos inventario_pinturas exitosa");
                response.put("database", connection.getCatalog());
                response.put("url", connection.getMetaData().getURL());
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "ERROR");
                response.put("message", "No se pudo establecer conexión con la base de datos");
                return ResponseEntity.status(500).body(response);
            }
        } catch (Exception e) {
            response.put("status", "ERROR");
            response.put("message", "Error al conectar con la base de datos: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/hello")
    public ResponseEntity<Map<String, String>> hello() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "¡Hola! Sistema de Inventario de Pinturas funcionando correctamente");
        response.put("status", "OK");
        return ResponseEntity.ok(response);
    }
    
    // ===== ENDPOINTS DE PRODUCTOS =====
    
    @GetMapping("/products")
    @Transactional(readOnly = true)
    public ResponseEntity<?> getAllProducts() {
        logger.info("🔍 [GET /api/products] - Iniciando consulta de todos los productos");
        try {
            List<Product> products = productService.findAll();
            Map<String, Object> response = new HashMap<>();
            response.put("status", "SUCCESS");
            response.put("data", products);
            response.put("total", products.size());
            logger.info("✅ [GET /api/products] - Productos obtenidos exitosamente. Total: {}", products.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("❌ [GET /api/products] - ERROR: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", "Error al obtener productos: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/products/{id}")
    public ResponseEntity<Map<String, Object>> getProductById(@PathVariable Integer id) {
        logger.info("🔍 [GET /api/products/{}] - Buscando producto por ID", id);
        Map<String, Object> response = new HashMap<>();
        try {
            Optional<Product> product = productService.findById(id);
            if (product.isPresent()) {
                response.put("status", "SUCCESS");
                response.put("data", product.get());
                logger.info("✅ [GET /api/products/{}] - Producto encontrado: {}", id, product.get().getName());
                return ResponseEntity.ok(response);
            } else {
                logger.warn("⚠️ [GET /api/products/{}] - Producto no encontrado", id);
                response.put("status", "ERROR");
                response.put("message", "Producto no encontrado");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            logger.error("❌ [GET /api/products/{}] - ERROR: {}", id, e.getMessage(), e);
            response.put("status", "ERROR");
            response.put("message", "Error interno del servidor: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @PostMapping("/products")
    public ResponseEntity<Map<String, Object>> createProduct(@Validated @RequestBody Product product) {
        logger.info("➕ [POST /api/products] - Creando nuevo producto: {}", product.getName());
        Map<String, Object> response = new HashMap<>();
        try {
            Product savedProduct = productService.saveProduct(product);
            response.put("status", "SUCCESS");
            response.put("message", "Producto creado exitosamente");
            response.put("data", savedProduct);
            logger.info("✅ [POST /api/products] - Producto creado exitosamente con ID: {}", savedProduct.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            logger.error("❌ [POST /api/products] - Error de validación: {}", e.getMessage(), e);
            response.put("status", "ERROR");
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            logger.error("❌ [POST /api/products] - Error interno: {}", e.getMessage(), e);
            response.put("status", "ERROR");
            response.put("message", "Error interno del servidor: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @PutMapping("/products/{id}")
    public ResponseEntity<Map<String, Object>> updateProduct(@PathVariable Integer id, @RequestBody Product productDetails) {
        logger.info("📝 [PUT /api/products/{}] - Actualizando producto", id);
        Map<String, Object> response = new HashMap<>();
        try {
            Product updatedProduct = productService.updateProduct(id, productDetails);
            response.put("status", "SUCCESS");
            response.put("message", "Producto actualizado exitosamente");
            response.put("data", updatedProduct);
            logger.info("✅ [PUT /api/products/{}] - Producto actualizado: {}", id, updatedProduct.getName());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            logger.error("❌ [PUT /api/products/{}] - Error de validación: {}", id, e.getMessage(), e);
            response.put("status", "ERROR");
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            logger.error("❌ [PUT /api/products/{}] - Error interno: {}", id, e.getMessage(), e);
            response.put("status", "ERROR");
            response.put("message", "Error interno del servidor: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @DeleteMapping("/products/{id}")
    public ResponseEntity<Map<String, Object>> deleteProduct(@PathVariable Integer id) {
        logger.info("🗑️ [DELETE /api/products/{}] - Eliminando producto", id);
        Map<String, Object> response = new HashMap<>();
        try {
            productService.deleteProduct(id);
            response.put("status", "SUCCESS");
            response.put("message", "Producto eliminado exitosamente");
            logger.info("✅ [DELETE /api/products/{}] - Producto eliminado exitosamente", id);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            logger.error("❌ [DELETE /api/products/{}] - Error de validación: {}", id, e.getMessage(), e);
            response.put("status", "ERROR");
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            logger.error("❌ [DELETE /api/products/{}] - Error interno: {}", id, e.getMessage(), e);
            response.put("status", "ERROR");
            response.put("message", "Error interno del servidor: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @GetMapping("/products/search")
    @Transactional(readOnly = true)
    public ResponseEntity<?> searchProducts(@RequestParam String name) {
        try {
            List<Product> products = productService.findByNameContaining(name);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "SUCCESS");
            response.put("data", products);
            response.put("total", products.size());
            response.put("searchTerm", name);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", "Error al buscar productos: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/products/low-stock")
    public ResponseEntity<?> getLowStockProducts() {
        try {
            List<Product> products = productService.findLowStockProducts();
            Map<String, Object> response = new HashMap<>();
            response.put("status", "SUCCESS");
            response.put("data", products);
            response.put("total", products.size());
            response.put("message", "Productos con stock bajo (stock <= punto de reorden)");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", "Error al obtener productos con stock bajo: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/products/category/{categoryId}")
    @Transactional(readOnly = true)
    public ResponseEntity<?> getProductsByCategory(@PathVariable Integer categoryId) {
        try {
            List<Product> products = productService.findByCategory(categoryId);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "SUCCESS");
            response.put("data", products);
            response.put("total", products.size());
            response.put("categoryId", categoryId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", "Error al obtener productos por categoría: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}