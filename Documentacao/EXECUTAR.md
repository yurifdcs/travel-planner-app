# 🚀 GUIA RÁPIDO - EXECUTAR TRAVEL PLANNER

## ✅ Pré-requisitos

- **Java 17 ou superior** (obrigatório)
- **Windows 10/11** com PowerShell

## 📥 1. Instalar Java (se não tiver)

### Opção A - Download Manual

1. Acesse: <https://adoptium.net/temurin/releases/>
2. Baixe **OpenJDK 17 LTS** para Windows x64
3. Execute o instalador (.msi)
4. Reinicie o terminal/PowerShell

### Opção B - Via Chocolatey (se tiver)

```powershell
choco install openjdk17
```

### Opção C - Via Winget

```powershell
winget install EclipseAdoptium.Temurin.17.JDK
```

## 🏃‍♂️ 2. Executar a Aplicação

### No PowerShell

```powershell
.\run.ps1
```

### No Prompt de Comando

```batch
run.bat
```

### Manual (se os scripts não funcionarem)

```batch
# Compilar
mvnw.cmd clean compile

# Executar
mvnw.cmd spring-boot:run
```

## 🌐 3. Acessar o Sistema

Quando aparecer a mensagem `"Started TravelPlannerApplication"`:

- **Site principal**: <http://localhost:8080>
- **Console H2 (banco)**: <http://localhost:8080/h2-console>

### Configurações H2

- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (deixar vazio)

## 🛑 4. Parar a Aplicação

- Pressione `Ctrl + C` no terminal
- Ou feche a janela do terminal

## 📋 5. Recursos Disponíveis

- ✅ **Dashboard** - Visão geral e nova viagem
- 🗺️ **Mapa interativo** - Rota com Leaflet.js
- 📝 **Checklist** - Itens de preparação
- 💰 **Custos** - Controle de gastos
- 📖 **Diário** - Registro da jornada

## 🔧 6. Solução de Problemas

### Java não encontrado

xx```
Erro: 'java' não é reconhecido...
`xx``

**Solução**: Instalar Java conforme item 1

### Porta 8080 ocupada

```Port 8080 was already in use


**Solução**: Matar processo ou usar outra porta:

```

mvnw.cmd spring-boot:run -Dserver.port=8081

`xx``

### Problemas de compilação

xx```

mvnw.cmd clean
mvnw.cmd compile

## 📞 Suporte

- Verifique se está na pasta correta do projeto
- Java 17+ instalado e no PATH
- Internet disponível (para baixar dependências)

---
🎯 **Objetivo**: Sistema funcionando em <http://localhost:8080>
