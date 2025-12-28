# =================================================================
# SCRIPT DE INSTALAÇÃO E EXECUÇÃO - TRAVEL PLANNER
# =================================================================

Write-Host "=== TRAVEL PLANNER - SETUP ===" -ForegroundColor Green
Write-Host ""

# Verificar se Java está instalado
Write-Host "1. Verificando Java..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Java encontrado!" -ForegroundColor Green
        Write-Host $javaVersion[0] -ForegroundColor Cyan
    }
} catch {
    Write-Host "✗ Java não encontrado!" -ForegroundColor Red
    Write-Host ""
    Write-Host "INSTALAÇÃO NECESSÁRIA:" -ForegroundColor Yellow
    Write-Host "1. Acesse: https://adoptium.net/temurin/releases/"
    Write-Host "2. Baixe o JDK 17 ou superior para Windows"
    Write-Host "3. Execute o instalador"
    Write-Host "4. Reinicie o PowerShell"
    Write-Host "5. Execute este script novamente"
    Write-Host ""
    Write-Host "OU execute este comando para instalar via Chocolatey:"
    Write-Host "choco install openjdk17" -ForegroundColor Cyan
    Write-Host ""
    Read-Host "Pressione Enter para sair"
    exit 1
}

Write-Host ""
Write-Host "2. Configurando banco de dados..." -ForegroundColor Yellow
Write-Host "✓ Usando H2 (banco em memória) - nenhuma instalação necessária" -ForegroundColor Green

Write-Host ""
Write-Host "3. Compilando o projeto..." -ForegroundColor Yellow
try {
    & .\mvnw.cmd clean compile -q
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Compilação concluída!" -ForegroundColor Green
    } else {
        throw "Erro na compilação"
    }
} catch {
    Write-Host "✗ Erro na compilação!" -ForegroundColor Red
    Write-Host "Executando limpeza..."
    & .\mvnw.cmd clean
    exit 1
}

Write-Host ""
Write-Host "4. Iniciando a aplicação..." -ForegroundColor Yellow
Write-Host "Aguarde alguns segundos para o Spring Boot inicializar..." -ForegroundColor Cyan
Write-Host ""

# Executar a aplicação
& .\mvnw.cmd spring-boot:run

Write-Host ""
Write-Host "Aplicação encerrada." -ForegroundColor Yellow