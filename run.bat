@echo off
echo ============================================
echo    TRAVEL PLANNER - EXECUTAR APLICACAO
echo ============================================
echo.

echo Verificando Java...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERRO] Java nao encontrado!
    echo.
    echo INSTALACAO NECESSARIA:
    echo 1. Acesse: https://adoptium.net/temurin/releases/
    echo 2. Baixe o JDK 17 ou superior para Windows
    echo 3. Execute o instalador
    echo 4. Reinicie o prompt de comando
    echo 5. Execute este script novamente
    echo.
    echo OU execute este comando para instalar via Chocolatey:
    echo choco install openjdk17
    echo.
    pause
    exit /b 1
)

echo [OK] Java encontrado!
echo.

echo Usando H2 (banco em memoria) - sem necessidade de instalacao
echo.

echo Compilando o projeto...
call mvnw.cmd clean compile -q
if %errorlevel% neq 0 (
    echo [ERRO] Falha na compilacao!
    pause
    exit /b 1
)

echo [OK] Compilacao concluida!
echo.

echo ============================================
echo   INICIANDO TRAVEL PLANNER...
echo ============================================
echo.
echo Aguarde alguns segundos para inicializar...
echo.
echo Quando aparecer "Started TravelPlannerApplication"
echo Acesse: http://localhost:8080
echo.
echo Para parar a aplicacao, pressione Ctrl+C
echo.

call mvnw.cmd spring-boot:run

echo.
echo Aplicacao encerrada.
pause