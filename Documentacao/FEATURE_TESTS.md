# 🧪 TESTES POR FEATURE - TRAVEL PLANNER

Sistema completo de testes organizados por feature, com controle via Feature Flags.

## 📁 ESTRUTURA DE TESTES

```
src/test/java/com/travel/features/
├── BaseFeatureTest.java                    # Classe base para todos os testes
├── EnabledIfFeature.java                   # Anotação customizada
├── FeatureFlagSystemTest.java              # Testes do sistema de flags
├── viagem/
│   └── ViagemFeatureTest.java             # Testes do módulo de viagem
├── parada/
│   └── ParadaFeatureTest.java             # Testes do módulo de parada
├── abastecimento/
│   └── AbastecimentoFeatureTest.java      # Testes de abastecimento
├── checklist/
│   └── ChecklistFeatureTest.java          # Testes de checklist
├── diariobordo/
│   └── DiarioBordoFeatureTest.java        # Testes de diário de bordo
├── dashboard/
│   └── DashboardFeatureTest.java          # Testes do dashboard
├── rota/
│   ├── RotaCalculationTest.java           # Testes de cálculo de rota
│   ├── RotaOptimizationTest.java          # Testes de otimização
│   └── ExternalMapsTest.java              # Testes de mapas externos
├── reports/
│   ├── ReportsGenerationTest.java         # Testes de geração de relatórios
│   ├── DataExportTest.java                # Testes de exportação
│   └── DataImportTest.java                # Testes de importação
└── experimental/
    ├── BetaFeaturesTest.java              # Testes de features beta
    ├── AiFeaturesTest.java                # Testes de IA/ML
    └── ExternalApiTest.java               # Testes de APIs externas
```

## 🎛️ CONTROLE VIA FEATURE FLAGS

### **Configuração no application.properties:**

```properties
# Módulos Principais
app.features.viagem-module=true
app.features.viagem-module-tests=true
app.features.parada-module=true
app.features.parada-module-tests=true
app.features.abastecimento-module=true
app.features.abastecimento-module-tests=true
app.features.checklist-module=true
app.features.checklist-module-tests=true
app.features.diario-bordo-module=true
app.features.diario-bordo-module-tests=true

# Dashboard
app.features.dashboard=true
app.features.dashboard-tests=true
app.features.dashboard-stats=true
app.features.dashboard-stats-tests=true
app.features.dashboard-charts=true
app.features.dashboard-charts-tests=true
app.features.dashboard-map=true
app.features.dashboard-map-tests=true

# Rota e Mapas
app.features.rota-calculation=true
app.features.rota-calculation-tests=true
app.features.rota-optimization=true
app.features.rota-optimization-tests=true
app.features.external-maps-integration=true
app.features.external-maps-integration-tests=true

# Funcionalidades Avançadas
app.features.reports=true
app.features.reports-tests=true
app.features.data-export=true
app.features.data-export-tests=true
app.features.data-import=false
app.features.data-import-tests=false
app.features.notifications=true
app.features.notifications-tests=true
app.features.offline-mode=false
app.features.offline-mode-tests=false

# Funcionalidades Experimentais
app.features.beta-features=false
app.features.beta-features-tests=false
app.features.ai-features=false
app.features.ai-features-tests=false
app.features.external-api-integration=false
app.features.external-api-integration-tests=false
```

## 🧪 TIPOS DE TESTES POR FEATURE

### **1. Testes de Viagem (`viagem/`)**
- ✅ Criação de viagem
- ✅ Listagem por status
- ✅ Cálculo de custo estimado
- ✅ Atualização de status
- ✅ Validação de dados

### **2. Testes de Parada (`parada/`)**
- ✅ Criação de parada
- ✅ Listagem por viagem
- ✅ Marcar como visitada
- ✅ Ordenação por ordem
- ✅ Filtro por tipo

### **3. Testes de Dashboard (`dashboard/`)**
- ✅ Estatísticas básicas
- ✅ Viagens recentes
- ✅ Dados para gráficos
- ✅ Métricas de desempenho
- ✅ Dados para mapa

### **4. Testes do Sistema de Feature Flags**
- ✅ Configuração de todas as features
- ✅ Features habilitadas por padrão
- ✅ Features experimentais desabilitadas
- ✅ Dependências entre features
- ✅ Status completo das features

## 🚀 COMO EXECUTAR OS TESTES

### **1. Executar todos os testes:**
```bash
mvn test
```

### **2. Executar testes de uma feature específica:**
```bash
# Testes de viagem
mvn test -Dtest=ViagemFeatureTest

# Testes de dashboard
mvn test -Dtest=DashboardFeatureTest

# Testes do sistema de feature flags
mvn test -Dtest=FeatureFlagSystemTest
```

### **3. Executar testes por package:**
```bash
# Todos os testes de features
mvn test -Dtest=com.travel.features.**

# Testes de uma feature específica
mvn test -Dtest=com.travel.features.viagem.**
```

### **4. Executar com perfil específico:**
```bash
# Perfil de desenvolvimento (mais testes habilitados)
mvn test -Dspring.profiles.active=dev

# Perfil de produção (testes experimentais desabilitados)
mvn test -Dspring.profiles.active=prod
```

## 📊 CONTROLE DE EXECUÇÃO

### **Usando a classe BaseFeatureTest:**

```java
public class MinhaFeatureTest extends BaseFeatureTest {
    
    @Test
    public void meuTeste() {
        runTestIfFeatureEnabled("viagem", () -> {
            // Código do teste só executa se feature estiver habilitada
            // ...
        });
    }
}
```

### **Usando anotações JUnit:**

```java
@Test
@EnabledIf("shouldRunViagemTests")
public void testViagem() {
    // Teste só executa se método shouldRunViagemTests() retornar true
}

private boolean shouldRunViagemTests() {
    return featureFlagService.isViagemEnabled();
}
```

### **Usando anotação customizada:**

```java
@Test
@EnabledIfFeature("viagem")
public void testViagem() {
    // Teste só executa se feature 'viagem' estiver habilitada
}
```

## 🎯 CENÁRIOS DE TESTE

### **Cenário 1: Desenvolvimento Completo**
```properties
# Habilitar todos os testes
app.features.*-tests=true
```

### **Cenário 2: Testes de Produção**
```properties
# Desabilitar testes experimentais
app.features.beta-features-tests=false
app.features.ai-features-tests=false
app.features.external-api-integration-tests=false
```

### **Cenário 3: Teste de Feature Específica**
```properties
# Desabilitar todos exceto viagem
app.features.viagem-module-tests=true
app.features.parada-module-tests=false
app.features.dashboard-tests=false
# ... outros false
```

### **Cenário 4: Teste de Performance**
```properties
# Habilitar apenas testes rápidos
app.features.dashboard-stats-tests=true
app.features.dashboard-charts-tests=false
app.features.dashboard-map-tests=false
```

## 📈 RELATÓRIOS DE TESTE

### **1. Ver resultado dos testes:**
```bash
mvn test
# Relatório gerado em: target/surefire-reports/
```

### **2. Relatório detalhado com Surefire:**
```bash
mvn surefire-report:report
# Relatório HTML em: target/site/surefire-report.html
```

### **3. Ver cobertura de código:**
```bash
mvn jacoco:report
# Relatório em: target/site/jacoco/index.html
```

## 🔧 CONFIGURAÇÕES AVANÇADAS

### **application-test.properties:**
```properties
# Configurações específicas para testes
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=create-drop
logging.level.com.travel=DEBUG

# Feature flags para testes
app.features.data-import-tests=true
app.features.beta-features-tests=true
```

### **Perfis de teste:**
```bash
# Teste com todas as features
mvn test -Dspring.profiles.active=test-all

# Teste apenas features estáveis
mvn test -Dspring.profiles.active=test-stable

# Teste features experimentais
mvn test -Dspring.profiles.active=test-experimental
```

## ✅ VERIFICAÇÃO RÁPIDA

```bash
# 1. Compilar
mvn clean compile

# 2. Executar teste do sistema de feature flags
mvn test -Dtest=FeatureFlagSystemTest

# 3. Executar alguns testes de features
mvn test -Dtest=ViagemFeatureTest
mvn test -Dtest=DashboardFeatureTest

# 4. Ver resultados
cat target/surefire-reports/TEST-*.xml | grep "errors\|failures"
```

## 🎊 SUCESSO!

O sistema de testes por feature está **100% configurado** e pronto para uso!

**Principais benefícios:**
- ✅ **Controle granular** por feature
- ✅ **Execução condicional** baseada em flags
- ✅ **Organização clara** por funcionalidade
- ✅ **Relatórios detalhados** por categoria
- ✅ **Configuração flexível** por ambiente