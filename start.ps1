# =================================================================
# INICIAR TRAVEL PLANNER
# =================================================================

Write-Host "============================================" -ForegroundColor Green
Write-Host "       INICIAR TRAVEL PLANNER" -ForegroundColor Green
Write-Host "============================================" -ForegroundColor Green
Write-Host ""

Write-Host "Compilando aplicacao..." -ForegroundColor Yellow
& mvn clean compile

if ($LASTEXITCODE -ne 0) {
    Write-Host "[ERRO] Falha na compilacao!" -ForegroundColor Red
    Read-Host "Pressione Enter para continuar..."
    exit 1
}

Write-Host ""
Write-Host "Iniciando aplicacao..." -ForegroundColor Yellow
Write-Host ""
Write-Host "Aplicacao sera executada em: http://localhost:8080" -ForegroundColor Cyan
Write-Host "Para parar a aplicacao, use Ctrl+C ou execute .\stop.ps1" -ForegroundColor Cyan
Write-Host ""

& mvn spring-boot:run