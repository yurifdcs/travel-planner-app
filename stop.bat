@echo off
echo ============================================
echo       PARAR TRAVEL PLANNER
echo ============================================
echo.

echo Procurando processos Java da aplicacao...

REM Encontrar processos Java que contenham "travel-planner" ou "TravelPlannerApplication"
for /f "tokens=1" %%i in ('jps -l ^| findstr "TravelPlannerApplication"') do (
    echo Parando processo %%i...
    taskkill /PID %%i /F
)

REM Alternativa: parar processos Java na porta 8080
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8080 ^| findstr LISTENING') do (
    echo Parando processo na porta 8080: %%a
    taskkill /PID %%a /F
)

echo.
echo Aplicacao parada!
pause