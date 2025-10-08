@echo off
echo.
echo =====================================
echo   SISTEMA DE INVENTARIO DE PINTURAS
echo =====================================
echo   Iniciando servidores...
echo.

cd /d "%~dp0"

echo [1/2] Iniciando Backend Spring Boot (Puerto 8080)...
start "Backend Spring Boot" cmd /k "mvn spring-boot:run"

timeout /t 10 /nobreak > nul

echo [2/2] Iniciando Frontend Angular (Puerto 4200)...
start "Frontend Angular" cmd /k "cd frontend && ng serve --port 4200"

echo.
echo ✅ Servidores iniciados exitosamente!
echo.
echo 📊 Dashboard:     http://localhost:4200
echo 🔌 API Backend:  http://localhost:8080/api/products
echo.
echo Presiona cualquier tecla para salir...
pause > nul