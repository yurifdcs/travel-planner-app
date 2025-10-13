# =================================================================
# PARAR TRAVEL PLANNER
# =================================================================

Write-Host "============================================" -ForegroundColor Red
Write-Host "       PARAR TRAVEL PLANNER" -ForegroundColor Red
Write-Host "============================================" -ForegroundColor Red
Write-Host ""

Write-Host "Procurando processos Java da aplicacao..." -ForegroundColor Yellow

# Encontrar processos Java que contenham "TravelPlannerApplication"
$javaProcesses = jps -l | Select-String "TravelPlannerApplication"

if ($javaProcesses) {
    foreach ($process in $javaProcesses) {
        $processId = ($process -split '\s+')[0]
        Write-Host "Parando processo $processId..." -ForegroundColor Yellow
        Stop-Process -Id $processId -Force -ErrorAction SilentlyContinue
    }
}

# Alternativa: parar processos na porta 8080
$portProcesses = netstat -aon | Select-String ":8080.*LISTENING"

if ($portProcesses) {
    foreach ($process in $portProcesses) {
        $processId = ($process -split '\s+')[-1]
        Write-Host "Parando processo na porta 8080: $processId" -ForegroundColor Yellow
        Stop-Process -Id $processId -Force -ErrorAction SilentlyContinue
    }
}

Write-Host ""
Write-Host "Aplicacao parada!" -ForegroundColor Green
Read-Host "Pressione Enter para continuar..."