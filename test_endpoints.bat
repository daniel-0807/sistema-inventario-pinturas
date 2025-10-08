@echo off
echo ================================================================
echo                 PRUEBAS COMPLETAS DE ENDPOINTS
echo ================================================================
echo.

timeout /t 5 /nobreak >nul

echo === ENDPOINTS DE CATEGORIAS ===
echo.

echo PRUEBA 1: GET /api/categories - Obtener todas las categorias
curl -X GET "http://localhost:8080/api/categories" -H "Content-Type: application/json"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 2: GET /api/categories/1 - Obtener categoria por ID
curl -X GET "http://localhost:8080/api/categories/1" -H "Content-Type: application/json"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 3: POST /api/categories - Crear nueva categoria
curl -X POST "http://localhost:8080/api/categories" -H "Content-Type: application/json" -d "{\"name\":\"Categoria Test\",\"description\":\"Descripcion de prueba\"}"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 4: PUT /api/categories/3 - Actualizar categoria
curl -X PUT "http://localhost:8080/api/categories/3" -H "Content-Type: application/json" -d "{\"name\":\"Categoria Actualizada\",\"description\":\"Descripcion actualizada\"}"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 5: DELETE /api/categories/3 - Eliminar categoria
curl -X DELETE "http://localhost:8080/api/categories/3" -H "Content-Type: application/json"
echo.
echo ----------------------------------------------------------------
echo.

echo === ENDPOINTS DE PRODUCTOS ===
echo.

echo PRUEBA 6: GET /api/products - Obtener todos los productos
curl -X GET "http://localhost:8080/api/products" -H "Content-Type: application/json"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 7: GET /api/products/1 - Obtener producto por ID
curl -X GET "http://localhost:8080/api/products/1" -H "Content-Type: application/json"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 8: GET /api/products/search?name=Pintura - Buscar productos por nombre
curl -X GET "http://localhost:8080/api/products/search?name=Pintura" -H "Content-Type: application/json"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 9: GET /api/products/category/1 - Productos por categoria
curl -X GET "http://localhost:8080/api/products/category/1" -H "Content-Type: application/json"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 10: GET /api/products/low-stock - Productos con stock bajo
curl -X GET "http://localhost:8080/api/products/low-stock" -H "Content-Type: application/json"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 11: POST /api/products - Crear nuevo producto
curl -X POST "http://localhost:8080/api/products" -H "Content-Type: application/json" -d "{\"name\":\"Producto Test\",\"sku\":\"TEST001\",\"description\":\"Producto de prueba\",\"price\":99.99,\"cost\":49.99,\"stockQuantity\":100,\"minStockLevel\":10,\"maxStockLevel\":500,\"categoryId\":1}"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 12: PUT /api/products/5 - Actualizar producto
curl -X PUT "http://localhost:8080/api/products/5" -H "Content-Type: application/json" -d "{\"name\":\"Producto Actualizado\",\"sku\":\"TEST001-UPD\",\"description\":\"Producto actualizado\",\"price\":119.99,\"cost\":59.99,\"stockQuantity\":150,\"minStockLevel\":15,\"maxStockLevel\":600,\"categoryId\":1}"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBA 13: DELETE /api/products/5 - Eliminar producto
curl -X DELETE "http://localhost:8080/api/products/5" -H "Content-Type: application/json"
echo.
echo ----------------------------------------------------------------
echo.

echo PRUEBAS COMPLETADAS!
echo ================================================================
pause