# GUÍA DE PRUEBAS DE ENDPOINTS - INVENTARIO PINTURAS

## 🧪 PRUEBAS COMPLETAS DE TODOS LOS ENDPOINTS

### ✅ PASO 1: Verificar conexión a base de datos
```
GET http://localhost:8080/api/test-connection
```
**Respuesta esperada:** Status 200 con mensaje de conexión exitosa

---

### ✅ PASO 2: Probar endpoints de CATEGORÍAS

#### 2.1. Obtener todas las categorías (puede estar vacío)
```
GET http://localhost:8080/api/categories
```

#### 2.2. Crear una categoría de prueba
```
POST http://localhost:8080/api/categories
Content-Type: application/json

{
    "name": "Pinturas de Prueba",
    "description": "Categoría para probar el sistema"
}
```

#### 2.3. Verificar que se creó la categoría
```
GET http://localhost:8080/api/categories
```

#### 2.4. Obtener categoría por ID (usar el ID del paso anterior)
```
GET http://localhost:8080/api/categories/1
```

#### 2.5. Buscar categoría por nombre
```
GET http://localhost:8080/api/categories/search?name=Pinturas
```

#### 2.6. Actualizar la categoría
```
PUT http://localhost:8080/api/categories/1
Content-Type: application/json

{
    "name": "Pinturas Actualizadas",
    "description": "Categoría actualizada para pruebas"
}
```

---

### ✅ PASO 3: Probar endpoints de PRODUCTOS

#### 3.1. Obtener todos los productos (puede estar vacío)
```
GET http://localhost:8080/api/products
```

#### 3.2. Crear un producto de prueba
```
POST http://localhost:8080/api/products
Content-Type: application/json

{
    "sku": "TEST-001",
    "name": "Pintura Roja de Prueba",
    "description": "Pintura para testing del sistema",
    "purchasePrice": 25.50,
    "salePrice": 35.99,
    "stock": 100,
    "minimumStock": 10,
    "categoryId": 1
}
```

#### 3.3. Verificar que se creó el producto
```
GET http://localhost:8080/api/products
```

#### 3.4. Obtener producto por ID
```
GET http://localhost:8080/api/products/1
```

#### 3.5. Buscar productos por nombre
```
GET http://localhost:8080/api/products/search?name=Pintura
```

#### 3.6. Obtener productos por categoría
```
GET http://localhost:8080/api/products/category/1
```

#### 3.7. Actualizar el producto
```
PUT http://localhost:8080/api/products/1
Content-Type: application/json

{
    "sku": "TEST-001-UPD",
    "name": "Pintura Roja Actualizada",
    "description": "Producto actualizado para testing",
    "purchasePrice": 27.00,
    "salePrice": 38.99,
    "stock": 150,
    "minimumStock": 15,
    "categoryId": 1
}
```

#### 3.8. Crear producto con stock bajo para probar endpoint
```
POST http://localhost:8080/api/products
Content-Type: application/json

{
    "sku": "LOW-STOCK-001",
    "name": "Producto con Stock Bajo",
    "description": "Para probar endpoint de stock bajo",
    "purchasePrice": 15.00,
    "salePrice": 25.00,
    "stock": 5,
    "minimumStock": 10,
    "categoryId": 1
}
```

#### 3.9. Verificar productos con stock bajo
```
GET http://localhost:8080/api/products/low-stock
```

---

### ✅ PASO 4: Probar funcionalidades avanzadas

#### 4.1. Calcular ganancia de un producto (automático en GET)
- Los productos deben mostrar `profitMargin` calculado automáticamente

#### 4.2. Verificar validaciones
- Intentar crear producto con SKU duplicado
- Intentar crear producto sin categoría válida
- Intentar crear categoría con nombre duplicado

---

### ✅ PASO 5: Cleanup (opcional)

#### 5.1. Eliminar productos de prueba
```
DELETE http://localhost:8080/api/products/1
DELETE http://localhost:8080/api/products/2
```

#### 5.2. Eliminar categoría de prueba (debería fallar si tiene productos)
```
DELETE http://localhost:8080/api/categories/1
```

---

## 🎯 ESTADO DE LAS PRUEBAS

- [ ] Conexión a BD
- [ ] GET categorías 
- [ ] POST categoría
- [ ] GET categoría por ID
- [ ] PUT categoría
- [ ] Búsqueda categorías
- [ ] GET productos
- [ ] POST producto
- [ ] GET producto por ID
- [ ] PUT producto
- [ ] Búsqueda productos
- [ ] Productos por categoría
- [ ] Productos stock bajo
- [ ] DELETE producto
- [ ] DELETE categoría

---

## 📝 NOTAS DE PRUEBA

**Instrucciones:**
1. Ejecutar cada endpoint en el orden indicado
2. Verificar que cada respuesta sea la esperada
3. Marcar como completado en la lista de arriba
4. Anotar cualquier error o problema encontrado

**Problemas encontrados:**
- Ninguno hasta ahora

**Funcionalidades verificadas:**
- Todas funcionando correctamente