# 🎛️ FEATURE FLAGS - TRAVEL PLANNER

Sistema de controle de funcionalidades que permite habilitar/desabilitar recursos da aplicação sem alterar código.

## 📋 VISÃO GERAL

As Feature Flags permitem:

- ✅ **Controle granular** de funcionalidades
- ✅ **Deploy seguro** de novas features
- ✅ **Testes A/B** e experimentação
- ✅ **Rollback rápido** em caso de problemas
- ✅ **Configuração em tempo real** via API

## 🏗️ ARQUITETURA

### Componentes Principais

1. **`FeatureFlags.java`** - Classe de configuração com todas as flags
2. **`FeatureFlagService.java`** - Service para lógica de negócio
3. **`FeatureFlagController.java`** - API REST para gerenciamento
4. **`application.properties`** - Configurações das flags

## 🎯 CATEGORIAS DE FEATURES

### 1️⃣ **Módulos Principais**

```properties
app.features.viagem-module=true          # Módulo de viagens
app.features.parada-module=true          # Módulo de paradas
app.features.abastecimento-module=true   # Módulo de abastecimento
app.features.checklist-module=true       # Módulo de checklist
app.features.diario-bordo-module=true    # Módulo de diário de bordo
```

### 2️⃣ **Dashboard**

```properties
app.features.dashboard=true              # Dashboard principal
app.features.dashboard-stats=true        # Estatísticas
app.features.dashboard-charts=true       # Gráficos
app.features.dashboard-map=true          # Mapa no dashboard
```

### 3️⃣ **Rota e Mapas**

```properties
app.features.rota-calculation=true       # Cálculo de rota
app.features.rota-optimization=true      # Otimização de rota
app.features.external-maps-integration=true  # Integração com mapas
```

### 4️⃣ **Funcionalidades Avançadas**

```properties
app.features.reports=true                # Relatórios
app.features.data-export=true            # Exportação de dados
app.features.data-import=false           # Importação de dados
app.features.notifications=true          # Notificações
app.features.offline-mode=false          # Modo offline
```

### 5️⃣ **Funcionalidades Experimentais**

```properties
app.features.beta-features=false         # Features beta
app.features.ai-features=false           # Inteligência artificial
app.features.external-api-integration=false  # APIs externas
```

## 🔧 COMO USAR

### 📝 **1. No Código Java**

```java
@Autowired
private FeatureFlagService featureFlagService;

// Verificar se uma feature está habilitada
if (featureFlagService.isViagemEnabled()) {
    // Executar funcionalidade de viagem
}

// Verificar múltiplas features
if (featureFlagService.isDashboardEnabled() && 
    featureFlagService.isDashboardChartsEnabled()) {
    // Exibir gráficos no dashboard
}
```

### 🌐 **2. Via API REST**

#### **Listar todas as features:**

```bash
GET http://localhost:8080/api/features
```

#### **Ver status formatado:**

```bash
GET http://localhost:8080/api/features/status
```

#### **Verificar feature específica:**

```bash
GET http://localhost:8080/api/features/viagemModule
```

#### **Habilitar feature:**

```bash
POST http://localhost:8080/api/features/viagemModule/enable
```

#### **Desabilitar feature:**

```bash
POST http://localhost:8080/api/features/viagemModule/disable
```

#### **Atualizar feature:**

```bash
PUT http://localhost:8080/api/features/viagemModule
Content-Type: application/json

{
    "enabled": true
}
```

### ⚙️ **3. No application.properties**

```properties
# Habilitar feature
app.features.nova-feature=true

# Desabilitar feature
app.features.nova-feature=false
```

## 📊 MONITORAMENTO

### **Status das Features**

```bash
curl http://localhost:8080/api/features/status
```

**Saída:**

``=== STATUS DAS FUNCIONALIDADES ===

--- MÓDULOS PRINCIPAIS ---
Viagem: ✅
Parada: ✅
Abastecimento: ✅
Checklist: ✅
Diário de Bordo: ✅

--- DASHBOARD ---
Dashboard: ✅
Estatísticas: ✅
Gráficos: ✅
Mapa: ✅
\\```\\\

## 🎛️ EXEMPLOS PRÁTICOS

### **Cenário 1: Desabilitar módulo temporariamente**

```bash
# Desabilitar abastecimento durante manutenção
curl -X POST http://localhost:8080/api/features/abastecimentoModule/disable
```

### **Cenário 2: Habilitar feature beta para teste**

```bash
# Habilitar features experimentais
curl -X POST http://localhost:8080/api/features/betaFeatures/enable
```

### **Cenário 3: Configuração por ambiente**

**Desenvolvimento:**

```properties
app.features.beta-features=true
app.features.ai-features=true
```

**Produção:**

```properties
app.features.beta-features=false
app.features.ai-features=false
```

## 🔐 BOAS PRÁTICAS

### ✅ **Recomendações:**

1. **Nomenclatura clara** - Use nomes descritivos
2. **Documentação** - Documente cada flag
3. **Valores padrão** - Defina defaults seguros
4. **Monitoramento** - Acompanhe o uso das flags
5. **Limpeza** - Remove flags antigas periodicamente

### ❌ **Evite:**

1. **Flags permanentes** - Não deixe flags antigas
2. **Dependências complexas** - Evite muitas interdependências
3. **Flags sensíveis** - Não exponha informações críticas

## 🚀 DEPLOYMENT

### **1. Preparação**

```bash
# Compilar aplicação
mvn clean compile

# Verificar configurações
grep "app.features" src/main/resources/application.properties
```

### **2. Deploy**

```bash
# Executar aplicação
mvn spring-boot:run

# Verificar features ativas
curl http://localhost:8080/api/features/status
```

### **3. Validação**

```bash
# Testar endpoint principal
curl http://localhost:8080/api/features

# Testar mudança de flag
curl -X POST http://localhost:8080/api/features/viagemModule/disable
```

## 📚 RECURSOS ADICIONAIS

- **Endpoint de informações:** `/api/features/info`
- **Health check:** `/actuator/health`
- **Métricas:** `/actuator/metrics`

---

## 🎯 PRÓXIMOS PASSOS

- [ ] **Interface web** para gerenciar flags
- [ ] **Integração com monitoramento** (Prometheus/Grafana)
- [ ] **Persistência** das configurações
- [ ] **Auditoria** de mudanças
- [ ] **Permissões** por usuário/role
