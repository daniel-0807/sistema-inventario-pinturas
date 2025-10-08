# 🎨 Sistema de Inventario de Pinturas

Sistema completo de inventario desarrollado con **Spring Boot** (backend) y **Angular** (frontend) para gestión de pinturas y materiales.

## 📋 Características

### ✅ **Backend (Spring Boot 3.2.12)**
- **API REST** completa con 19 endpoints
- **Base de datos MySQL** con esquema completo
- **Sistema de logging mejorado** con emojis para fácil identificación:
  - 🔍 Requests/Búsquedas
  - ✅ Operaciones exitosas
  - ❌ Errores detectados
  - 📊 Métricas y estadísticas
- **CRUD completo** para productos y categorías
- **Gestión de stock** con alertas de stock bajo
- **Validaciones** de negocio y datos

### ✅ **Frontend (Angular 18.2.0)**
- **Dashboard interactivo** con métricas en tiempo real
- **Interfaz responsive** con Bootstrap 5.3.3
- **Gestión completa de productos**:
  - ✏️ **Editar productos** con modal y formulario completo
  - 🗑️ **Eliminar productos** con confirmación de seguridad
  - 📊 **Visualización de métricas** de inventario
- **Componentes standalone** con TypeScript estricto
- **Manejo de errores** integrado con logging visual

```
SistemaPintura/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/inventariopinturas/
│   │   │       └── InventarioPinturasApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/
│       └── resources/
└── pom.xml
```

## Tecnologías Utilizadas

- **Spring Boot 3.2.0**: Framework principal
- **Java 17**: Versión de Java
- **Maven**: Gestión de dependencias
- **MySQL**: Base de datos
- **JPA/Hibernate**: ORM para persistencia de datos
- **Tomcat Embebido**: Servidor web

## Dependencias Incluidas

- `spring-boot-starter-web`: Para crear aplicaciones web
- `spring-boot-starter-data-jpa`: Para persistencia con JPA/Hibernate
- `spring-boot-starter-validation`: Para validaciones
- `mysql-connector-j`: Driver de MySQL
- `spring-boot-starter-test`: Para pruebas unitarias

## Configuración de Base de Datos

La aplicación se conecta a MySQL con la siguiente configuración:

- **Base de datos**: `inventario_pinturas`
- **Usuario**: `root`
- **Contraseña**: `1234`
- **Puerto**: `3306` (por defecto)
- **URL**: `jdbc:mysql://localhost:3306/inventario_pinturas`

### Configuración de Hibernate:
- **DDL Auto**: `update` (crea/actualiza tablas automáticamente)
- **Show SQL**: `true` (muestra las consultas SQL en consola)
- **Format SQL**: `true` (formatea las consultas para mejor legibilidad)

## Ejecutar la Aplicación

### Compilar el proyecto:
```bash
mvn clean compile
```

### Ejecutar la aplicación:
```bash
mvn spring-boot:run
```

La aplicación se ejecutará en: `http://localhost:8080`

## Endpoints Disponibles

### 🧪 Endpoints de Prueba:
- **GET** `http://localhost:8080/api/hello` - Saludo básico del sistema
- **GET** `http://localhost:8080/api/test-connection` - Prueba de conexión a la base de datos

### 📂 Endpoints de Categorías:
- **GET** `http://localhost:8080/api/categories` - Listar todas las categorías
- **POST** `http://localhost:8080/api/categories` - Crear nueva categoría

### 🛍️ Endpoints de Productos:
- **GET** `http://localhost:8080/api/products` - Listar todos los productos
- **GET** `http://localhost:8080/api/products/{id}` - Obtener producto por ID
- **POST** `http://localhost:8080/api/products` - Crear nuevo producto
- **PUT** `http://localhost:8080/api/products/{id}` - Actualizar producto
- **DELETE** `http://localhost:8080/api/products/{id}` - Eliminar producto
- **GET** `http://localhost:8080/api/products/search?name=texto` - Buscar productos
- **GET** `http://localhost:8080/api/products/low-stock` - Productos con stock bajo
- **GET** `http://localhost:8080/api/products/category/{categoryId}` - Productos por categoría

> 📋 **Ver ejemplos detallados en**: `API_ENDPOINTS.md`

## Configuración

La configuración se encuentra en `src/main/resources/application.properties`:

- Puerto del servidor: 8080
- Nombre de la aplicación: inventario-pinturas
- Configuración completa de MySQL y JPA/Hibernate
- Logging nivel DEBUG para el paquete de la aplicación y SQL

## Próximos Pasos

Esta es una estructura básica lista para comenzar el desarrollo. Puedes agregar:

- Modelos de datos (entidades)
- Controladores REST
- Servicios de negocio
- Configuración de base de datos
- Validaciones
- Y más funcionalidades según las necesidades del proyecto

## Estado del Proyecto

✅ Estructura básica de Spring Boot creada
✅ Compilación exitosa
✅ Aplicación ejecutándose correctamente
✅ **Conexión a MySQL configurada y funcionando**
✅ **Base de datos inventario_pinturas conectada**
✅ **JPA/Hibernate configurado correctamente**
✅ **Entidades Category y Product creadas**
✅ **Repositorios JPA configurados**
✅ **Servicios de negocio implementados**
✅ **API REST completa para productos y categorías**
✅ **Endpoints de prueba funcionando**
🔄 **¡LISTO PARA AGREGAR PRODUCTOS!**

## Verificación de Conexión

Para verificar que todo está funcionando correctamente:

1. **Compilar**: `mvn clean compile`
2. **Ejecutar**: `mvn spring-boot:run`
3. **Probar básico**: Abrir http://localhost:8080/api/hello
4. **Base de datos**: Abrir http://localhost:8080/api/test-connection
5. **Categorías**: Abrir http://localhost:8080/api/categories
6. **Productos**: Abrir http://localhost:8080/api/products

## Estructura de Base de Datos

La aplicación creará automáticamente las siguientes tablas en MySQL:
- `categories` - Categorías de productos
- `products` - Productos del inventario

## Próximos Pasos

✅ **Crear categorías** usando `POST /api/categories`
✅ **Agregar productos** usando `POST /api/products`  
✅ **Gestionar inventario** con las APIs disponibles

### Ejemplo Rápido:
```bash
# 1. Crear categoría
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{"name": "Pinturas", "description": "Pinturas para interiores y exteriores"}'

# 2. Crear producto
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"sku": "PINTU-001", "name": "Pintura Blanca", "category": {"id": 1}, "costPrice": 25.50, "salePrice": 45.00}'
```