@echo off
echo ============================================
echo       INICIAR TRAVEL PLANNER
echo ============================================
echo.

echo Compilando aplicacao...
mvn clean compile

if %errorlevel% neq 0 (
    echo [ERRO] Falha na compilacao!
    pause
    exit /b 1
)

echo.
echo Iniciando aplicacao...
echo.
echo Aplicacao sera executada em: http://localhost:8080
echo Para parar a aplicacao, use Ctrl+C ou execute stop.bat
echo.

mvn spring-boot:run