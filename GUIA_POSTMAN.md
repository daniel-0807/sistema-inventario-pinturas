# 🧪 Guía de Pruebas en Postman - Sistema de Inventario de Pinturas

## ⚙️ Configuración Inicial

**Base URL:** `http://localhost:8080`

---

## 🔍 **PASO 1: Verificar que el Servidor Esté Funcionando**

### 1.1 Prueba Básica
```
GET http://localhost:8080/api/hello
```
**Método:** GET  
**Headers:** No necesarios  
**Respuesta esperada:**
```json
{
    "message": "¡Hola! Sistema de Inventario de Pinturas funcionando correctamente",
    "status": "OK"
}
```

### 1.2 Verificar Conexión a Base de Datos
```
GET http://localhost:8080/api/test-connection
```
**Método:** GET  
**Respuesta esperada:**
```json
{
    "status": "SUCCESS",
    "message": "Conexión a la base de datos inventario_pinturas exitosa",
    "database": "inventario_pinturas",
    "url": "jdbc:mysql://localhost:3306/inventario_pinturas"
}
```

---

## 📂 **PASO 2: Gestión de Categorías**

### 2.1 Listar Categorías (Inicialmente Vacío)
```
GET http://localhost:8080/api/categories
```
**Método:** GET  
**Respuesta esperada:** `[]` (lista vacía)

### 2.2 Crear Primera Categoría: "Pinturas"
```
POST http://localhost:8080/api/categories
```
**Método:** POST  
**Headers:**
```
Content-Type: application/json
```
**Body (JSON):**
```json
{
    "name": "Pinturas",
    "description": "Pinturas para interiores y exteriores"
}
```
**Respuesta esperada:**
```json
{
    "status": "SUCCESS",
    "message": "Categoría creada exitosamente",
    "data": {
        "id": 1,
        "name": "Pinturas",
        "description": "Pinturas para interiores y exteriores",
        "createdAt": "2025-10-02T22:48:30.000"
    }
}
```

### 2.3 Crear Segunda Categoría: "Herramientas"
```
POST http://localhost:8080/api/categories
```
**Método:** POST  
**Headers:**
```
Content-Type: application/json
```
**Body (JSON):**
```json
{
    "name": "Herramientas",
    "description": "Herramientas y equipos de pintura"
}
```

### 2.4 Crear Tercera Categoría: "Accesorios"
```
POST http://localhost:8080/api/categories
```
**Método:** POST  
**Headers:**
```
Content-Type: application/json
```
**Body (JSON):**
```json
{
    "name": "Accesorios",
    "description": "Rodillos, brochas y accesorios de pintura"
}
```

### 2.5 Verificar que se Crearon las Categorías
```
GET http://localhost:8080/api/categories
```
**Respuesta esperada:** Lista con las 3 categorías creadas

---

## 🛍️ **PASO 3: Gestión de Productos**

### 3.1 Listar Productos (Inicialmente Vacío)
```
GET http://localhost:8080/api/products
```
**Método:** GET  
**Respuesta esperada:** `[]` (lista vacía)

### 3.2 Crear Primer Producto: "Pintura Blanca"
```
POST http://localhost:8080/api/products
```
**Método:** POST  
**Headers:**
```
Content-Type: application/json
```
**Body (JSON):**
```json
{
    "sku": "PINTU-001",
    "name": "Pintura Blanca Interior",
    "description": "Pintura blanca mate para interiores de alta calidad",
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
**Respuesta esperada:**
```json
{
    "status": "SUCCESS",
    "message": "Producto creado exitosamente",
    "data": {
        "id": 1,
        "sku": "PINTU-001",
        "name": "Pintura Blanca Interior",
        "description": "Pintura blanca mate para interiores de alta calidad",
        "category": {
            "id": 1,
            "name": "Pinturas"
        },
        "unit": "galón",
        "costPrice": 25.50,
        "salePrice": 45.00,
        "stock": 100.0,
        "reorderPoint": 10.0,
        "createdAt": "2025-10-02T22:49:00.000",
        "updatedAt": "2025-10-02T22:49:00.000"
    }
}
```

### 3.3 Crear Segundo Producto: "Pintura Azul"
```
POST http://localhost:8080/api/products
```
**Body (JSON):**
```json
{
    "sku": "PINTU-002",
    "name": "Pintura Azul Exterior",
    "description": "Pintura azul resistente para exteriores",
    "category": {
        "id": 1
    },
    "unit": "galón",
    "costPrice": 28.00,
    "salePrice": 50.00,
    "stock": 75.0,
    "reorderPoint": 8.0
}
```

### 3.4 Crear Tercer Producto: "Rodillo"
```
POST http://localhost:8080/api/products
```
**Body (JSON):**
```json
{
    "sku": "RODI-001",
    "name": "Rodillo 9 pulgadas",
    "description": "Rodillo de pelo sintético para pintura",
    "category": {
        "id": 3
    },
    "unit": "pieza",
    "costPrice": 8.00,
    "salePrice": 15.00,
    "stock": 50.0,
    "reorderPoint": 5.0
}
```

### 3.5 Crear Cuarto Producto: "Brocha"
```
POST http://localhost:8080/api/products
```
**Body (JSON):**
```json
{
    "sku": "BROC-001",
    "name": "Brocha 4 pulgadas",
    "description": "Brocha de cerda natural para acabados finos",
    "category": {
        "id": 3
    },
    "unit": "pieza",
    "costPrice": 12.00,
    "salePrice": 22.00,
    "stock": 2.0,
    "reorderPoint": 3.0
}
```

---

## 🔍 **PASO 4: Probar Funcionalidades Avanzadas**

### 4.1 Listar Todos los Productos
```
GET http://localhost:8080/api/products
```

### 4.2 Obtener Producto por ID
```
GET http://localhost:8080/api/products/1
```

### 4.3 Buscar Productos por Nombre
```
GET http://localhost:8080/api/products/search?name=pintura
```

### 4.4 Productos con Stock Bajo (stock <= reorderPoint)
```
GET http://localhost:8080/api/products/low-stock
```
*Debería devolver la "Brocha" porque tiene stock 2.0 y reorderPoint 3.0*

### 4.5 Productos por Categoría (Pinturas)
```
GET http://localhost:8080/api/products/category/1
```

### 4.6 Productos por Categoría (Accesorios)
```
GET http://localhost:8080/api/products/category/3
```

---

## ✏️ **PASO 5: Probar Actualizaciones**

### 5.1 Actualizar Precio de un Producto
```
PUT http://localhost:8080/api/products/1
```
**Método:** PUT  
**Headers:**
```
Content-Type: application/json
```
**Body (JSON):**
```json
{
    "salePrice": 48.00,
    "stock": 95.0
}
```

### 5.2 Verificar que se Actualizó
```
GET http://localhost:8080/api/products/1
```

---

## ❌ **PASO 6: Probar Validaciones**

### 6.1 Intentar Crear Producto con SKU Duplicado
```
POST http://localhost:8080/api/products
```
**Body (JSON):**
```json
{
    "sku": "PINTU-001",
    "name": "Otra Pintura",
    "costPrice": 30.00
}
```
**Respuesta esperada:** Error 400 con mensaje de SKU duplicado

### 6.2 Intentar Crear Producto sin Nombre
```
POST http://localhost:8080/api/products
```
**Body (JSON):**
```json
{
    "sku": "TEST-001",
    "costPrice": 30.00
}
```
**Respuesta esperada:** Error 400 con mensaje de validación

### 6.3 Intentar Crear Categoría Duplicada
```
POST http://localhost:8080/api/categories
```
**Body (JSON):**
```json
{
    "name": "Pinturas",
    "description": "Categoría duplicada"
}
```
**Respuesta esperada:** Error 400 con mensaje de nombre duplicado

---

## 🗑️ **PASO 7: Probar Eliminación**

### 7.1 Eliminar un Producto
```
DELETE http://localhost:8080/api/products/4
```
**Método:** DELETE  
**Respuesta esperada:**
```json
{
    "status": "SUCCESS",
    "message": "Producto eliminado exitosamente"
}
```

### 7.2 Verificar que se Eliminó
```
GET http://localhost:8080/api/products/4
```
**Respuesta esperada:** Error 404 Not Found

---

## ✅ **Checklist de Pruebas**

- [ ] ✅ Servidor funcionando (`/api/hello`)
- [ ] ✅ Conexión a BD (`/api/test-connection`)
- [ ] ✅ Crear 3 categorías
- [ ] ✅ Listar categorías
- [ ] ✅ Crear 4 productos
- [ ] ✅ Listar productos
- [ ] ✅ Obtener producto por ID
- [ ] ✅ Buscar productos por nombre
- [ ] ✅ Productos con stock bajo
- [ ] ✅ Productos por categoría
- [ ] ✅ Actualizar producto
- [ ] ✅ Validar SKU duplicado
- [ ] ✅ Validar campos obligatorios
- [ ] ✅ Eliminar producto

---

## 🚨 **Códigos de Estado Esperados**

- **200 OK**: GET requests exitosos
- **201 Created**: POST requests exitosos
- **400 Bad Request**: Errores de validación
- **404 Not Found**: Recurso no encontrado
- **500 Internal Server Error**: Errores del servidor

---

## 📝 **Notas Importantes**

1. **Orden de pruebas**: Crear categorías ANTES que productos
2. **Headers**: Siempre incluir `Content-Type: application/json` en POST/PUT
3. **IDs**: Los IDs se auto-generan, usar los devueltos en las respuestas
4. **Validaciones**: El sistema valida SKU único y campos obligatorios
5. **Relaciones**: Los productos requieren categorías válidas

¡Empieza con el PASO 1 y sigue la secuencia! 🚀