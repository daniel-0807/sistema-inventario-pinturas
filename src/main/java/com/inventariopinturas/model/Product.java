package com.inventariopinturas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Size(max = 50, message = "El SKU no puede exceder 50 caracteres")
    @Column(unique = true, length = 50)
    private String sku;
    
    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(max = 150, message = "El nombre no puede exceder 150 caracteres")
    @Column(nullable = false, length = 150)
    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    @JsonIgnoreProperties("products")
    private Category category;
    
    @Size(max = 20, message = "La unidad no puede exceder 20 caracteres")
    @Column(length = 20)
    private String unit = "unit";
    
    @NotNull(message = "El precio de costo es obligatorio")
    @DecimalMin(value = "0.00", message = "El precio de costo debe ser mayor o igual a 0")
    @Column(name = "cost_price", precision = 12, scale = 2, nullable = false)
    private BigDecimal costPrice = BigDecimal.ZERO;
    
    @DecimalMin(value = "0.00", message = "El precio de venta debe ser mayor o igual a 0")
    @Column(name = "sale_price", precision = 12, scale = 2)
    private BigDecimal salePrice = BigDecimal.ZERO;
    
    @DecimalMin(value = "0.00", message = "El stock debe ser mayor o igual a 0")
    @Column(precision = 12, scale = 2)
    private BigDecimal stock = BigDecimal.ZERO;
    
    @DecimalMin(value = "0.00", message = "El punto de reorden debe ser mayor o igual a 0")
    @Column(name = "reorder_point", precision = 12, scale = 2)
    private BigDecimal reorderPoint = BigDecimal.ZERO;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Constructores
    public Product() {}
    
    public Product(String name, BigDecimal costPrice) {
        this.name = name;
        this.costPrice = costPrice;
    }
    
    public Product(String sku, String name, BigDecimal costPrice, BigDecimal salePrice) {
        this.sku = sku;
        this.name = name;
        this.costPrice = costPrice;
        this.salePrice = salePrice;
    }
    
    // Getters y Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getSku() {
        return sku;
    }
    
    public void setSku(String sku) {
        this.sku = sku;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Category getCategory() {
        return category;
    }
    
    public void setCategory(Category category) {
        this.category = category;
    }
    
    public String getUnit() {
        return unit;
    }
    
    public void setUnit(String unit) {
        this.unit = unit;
    }
    
    public BigDecimal getCostPrice() {
        return costPrice;
    }
    
    public void setCostPrice(BigDecimal costPrice) {
        this.costPrice = costPrice;
    }
    
    public BigDecimal getSalePrice() {
        return salePrice;
    }
    
    public void setSalePrice(BigDecimal salePrice) {
        this.salePrice = salePrice;
    }
    
    public BigDecimal getStock() {
        return stock;
    }
    
    public void setStock(BigDecimal stock) {
        this.stock = stock;
    }
    
    public BigDecimal getReorderPoint() {
        return reorderPoint;
    }
    
    public void setReorderPoint(BigDecimal reorderPoint) {
        this.reorderPoint = reorderPoint;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    // Métodos de utilidad
    public boolean isLowStock() {
        return stock.compareTo(reorderPoint) <= 0;
    }
    
    public BigDecimal getProfitMargin() {
        if (costPrice.compareTo(BigDecimal.ZERO) > 0) {
            return salePrice.subtract(costPrice).divide(costPrice, 4, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }
    
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", sku='" + sku + '\'' +
                ", name='" + name + '\'' +
                ", unit='" + unit + '\'' +
                ", costPrice=" + costPrice +
                ", salePrice=" + salePrice +
                ", stock=" + stock +
                ", reorderPoint=" + reorderPoint +
                '}';
    }
}