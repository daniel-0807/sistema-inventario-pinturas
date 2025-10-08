# API Endpoints - Sistema de Inventario de Pinturas

## 🎯 Endpoints Principales

### Base URL: `http://localhost:8080/api`

---

## 📂 **CATEGORÍAS**

### 1. Listar todas las categorías
```
GET /api/categories
```
**Respuesta:** Lista de categorías ordenadas por nombre

### 2. Crear nueva categoría
```
POST /api/categories
Content-Type: application/json

{
    "name": "Pinturas",
    "description": "Pinturas para interiores y exteriores"
}
```

**Ejemplo de respuesta exitosa:**
```json
{
    "status": "SUCCESS",
    "message": "Categoría creada exitosamente",
    "data": {
        "id": 1,
        "name": "Pinturas",
        "description": "Pinturas para interiores y exteriores",
        "createdAt": "2025-10-02T22:47:00.000"
    }
}
```

---

## 🛍️ **PRODUCTOS**

### 1. Listar todos los productos
```
GET /api/products
```

### 2. Obtener producto por ID
```
GET /api/products/{id}
```

### 3. Crear nuevo producto
```
POST /api/products
Content-Type: application/json

{
    "sku": "PINTU-001",
    "name": "Pintura Blanca Interior",
    "description": "Pintura blanca mate para interiores",
    "category": {
        "id": 1
    },
    "unit": "galón",
    "costPrice": 25.50,
    "salePrice": 45.00,
    "stock": 100.0,
    "reorderPoint": 10.0
}
```

**Ejemplo de respuesta exitosa:**
```json
{
    "status": "SUCCESS",
    "message": "Producto creado exitosamente",
    "data": {
        "id": 1,
        "sku": "PINTU-001",
        "name": "Pintura Blanca Interior",
        "description": "Pintura blanca mate para interiores",
        "category": {
            "id": 1,
            "name": "Pinturas"
        },
        "unit": "galón",
        "costPrice": 25.50,
        "salePrice": 45.00,
        "stock": 100.0,
        "reorderPoint": 10.0,
        "createdAt": "2025-10-02T22:48:00.000",
        "updatedAt": "2025-10-02T22:48:00.000"
    }
}
```

### 4. Actualizar producto
```
PUT /api/products/{id}
Content-Type: application/json

{
    "salePrice": 50.00,
    "stock": 95.0
}
```

### 5. Eliminar producto
```
DELETE /api/products/{id}
```

### 6. Buscar productos por nombre
```
GET /api/products/search?name=pintura
```

### 7. Productos con stock bajo
```
GET /api/products/low-stock
```

### 8. Productos por categoría
```
GET /api/products/category/{categoryId}
```

---

## 🧪 **ENDPOINTS DE PRUEBA**

### Verificar conexión a base de datos
```
GET /api/test-connection
```

### Saludo básico
```
GET /api/hello
```

---

## 📋 **Ejemplos de Categorías para Crear**

### Categoría 1: Pinturas
```json
{
    "name": "Pinturas",
    "description": "Pinturas para interiores y exteriores"
}
```

### Categoría 2: Herramientas
```json
{
    "name": "Herramientas",
    "description": "Herramientas y equipos de pintura"
}
```

### Categoría 3: Accesorios
```json
{
    "name": "Accesorios",
    "description": "Rodillos, brochas y accesorios de pintura"
}
```

---

## 📋 **Ejemplos de Productos para Crear**

### Producto 1: Pintura Blanca
```json
{
    "sku": "PINTU-001",
    "name": "Pintura Blanca Interior",
    "description": "Pintura blanca mate para interiores de alta calidad",
    "category": {"id": 1},
    "unit": "galón",
    "costPrice": 25.50,
    "salePrice": 45.00,
    "stock": 100.0,
    "reorderPoint": 10.0
}
```

### Producto 2: Rodillo
```json
{
    "sku": "RODI-001",
    "name": "Rodillo 9 pulgadas",
    "description": "Rodillo de pelo sintético para pintura",
    "category": {"id": 3},
    "unit": "pieza",
    "costPrice": 8.00,
    "salePrice": 15.00,
    "stock": 50.0,
    "reorderPoint": 5.0
}
```

### Producto 3: Brocha
```json
{
    "sku": "BROC-001",
    "name": "Brocha 4 pulgadas",
    "description": "Brocha de cerda natural para acabados finos",
    "category": {"id": 3},
    "unit": "pieza",
    "costPrice": 12.00,
    "salePrice": 22.00,
    "stock": 30.0,
    "reorderPoint": 3.0
}
```

---

## ⚠️ **Códigos de Respuesta**

- **200 OK**: Operación exitosa
- **201 Created**: Recurso creado exitosamente
- **400 Bad Request**: Error en los datos enviados
- **404 Not Found**: Recurso no encontrado
- **500 Internal Server Error**: Error interno del servidor

---

## 🚀 **Cómo Probar**

1. **Usar Postman, Insomnia o curl**
2. **Crear primero las categorías**
3. **Luego crear productos asociados a las categorías**
4. **Probar las operaciones de búsqueda y filtrado**

### Ejemplo con curl:
```bash
# Crear categoría
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{"name": "Pinturas", "description": "Pinturas para interiores y exteriores"}'

# Crear producto
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"sku": "PINTU-001", "name": "Pintura Blanca Interior", "category": {"id": 1}, "costPrice": 25.50, "salePrice": 45.00}'
```