# 📋 Sistema de Menu Dinâmico - Travel Planner

## 📖 Visão Geral

O Sistema de Menu Dinâmico do Travel Planner permite controlar quais funcionalidades aparecem no menu lateral da aplicação através de configurações. Este sistema é baseado em **Feature Flags** e oferece controle granular sobre cada seção e sub-funcionalidade.

## 🏗️ Arquitetura do Sistema

### 1. Componentes Principais

```
MenuDeFuncionalidades.java (Configuração)
├── DetalhesConfig (Detalhes da Viagem)
├── RotaMapaConfig (Rota e Mapa)
├── ChecklistConfig (Checklist)
├── DiarioBordoConfig (Diário de Bordo)
├── CustosConfig (Custos)
└── ExtrasConfig (Funcionalidades Extras)
```

### 2. Camadas de Serviço

- **MenuDeFuncionalidadesService**: Serviço principal para verificar estados
- **MenuController**: API REST para consultas via AJAX
- **WebController**: Integração com templates Thymeleaf

## ⚙️ Configuração do Menu

### Arquivo application.properties

```properties
# ====================================
# MENU DE FUNCIONALIDADES - CONTROLES PRINCIPAIS
# ====================================

# Funcionalidades principais do menu
app.menu.detalhes-viagem=true
app.menu.rota-e-mapa=true
app.menu.checklist=true
app.menu.diario-bordo=true
app.menu.custos=true
app.menu.funcionalidades-extras=true

# ====================================
# CONTROLES DE TESTE POR FUNCIONALIDADE
# ====================================

# Controles de teste (todos em false conforme solicitado)
app.menu.detalhes-viagem-tests=false
app.menu.rota-e-mapa-tests=false
app.menu.checklist-tests=false
app.menu.diario-bordo-tests=false
app.menu.custos-tests=false
app.menu.funcionalidades-extras-tests=false

# ====================================
# SUB-FUNCIONALIDADES - DETALHES DA VIAGEM
# ====================================

app.menu.detalhes.informacoes-basicas=true
app.menu.detalhes.dados-veiculo=true
app.menu.detalhes.estimativas-custo=true

# ====================================
# SUB-FUNCIONALIDADES - ROTA E MAPA
# ====================================

app.menu.rota.calculo-rota=true
app.menu.rota.otimizacao-rota=true
app.menu.rota.mapas-externos=true
app.menu.rota.paradas-planejadas=true

# ====================================
# SUB-FUNCIONALIDADES - CHECKLIST
# ====================================

app.menu.checklist.tarefas-preparacao=true
app.menu.checklist.documentos-necessarios=true
app.menu.checklist.equipamentos=true
app.menu.checklist.financeiro=true

# ====================================
# SUB-FUNCIONALIDADES - DIÁRIO DE BORDO
# ====================================

app.menu.diario.registros-viagem=true
app.menu.diario.condicao-estrada=true
app.menu.diario.condicao-clima=true
app.menu.diario.localizacao-gps=true

# ====================================
# SUB-FUNCIONALIDADES - CUSTOS
# ====================================

app.menu.custos.abastecimentos=true
app.menu.custos.controle-gastos=true
app.menu.custos.relatorio-financeiro=true
app.menu.custos.exportacao-dados=true

# ====================================
# SUB-FUNCIONALIDADES - FUNCIONALIDADES EXTRAS
# ====================================

app.menu.extras.dashboard=true
app.menu.extras.estatisticas=true
app.menu.extras.graficos=true
app.menu.extras.notificacoes=true
```

## 🔧 Como Usar o Sistema

### 1. Verificação Via Serviço (Java)

```java
@Autowired
private MenuDeFuncionalidadesService menuService;

// Verificar funcionalidade principal
if (menuService.shouldShowDetalhesViagem()) {
    // Mostrar seção "Detalhes da Viagem"
}

// Verificar sub-funcionalidade
if (menuService.shouldShowInformacoesBasicas()) {
    // Mostrar "Informações Básicas" dentro de "Detalhes"
}

// Verificar se funcionalidade está completamente habilitada
if (menuService.isFeatureCompletelyEnabled("detalhes")) {
    // Todas as sub-funcionalidades de detalhes estão ativas
}
```

### 2. API REST (JavaScript/AJAX)

```javascript
// Obter estrutura completa do menu
fetch('/api/menu/estrutura')
    .then(response => response.json())
    .then(data => {
        console.log('Menu:', data.menu);
        console.log('Total de itens:', data.totalItens);
    });

// Verificar status de uma funcionalidade específica
fetch('/api/menu/funcionalidade/detalhes')
    .then(response => response.json())
    .then(data => {
        if (data.habilitada) {
            // Funcionalidade está habilitada
        }
    });

// Obter resumo das funcionalidades
fetch('/api/menu/resumo')
    .then(response => response.json())
    .then(data => {
        console.log(data.resumo);
    });
```

### 3. Templates Thymeleaf

```html
<!-- Verificar via controller -->
<div th:if="${totalFuncionalidades > 0}">
    <p th:text="'Total de funcionalidades: ' + ${totalFuncionalidades}"></p>
</div>

<!-- Usar JavaScript para menu dinâmico -->
<script>
    loadMenuData(); // Carrega menu via AJAX
</script>
```

## 📊 Endpoints da API

### GET /api/menu/status

Retorna o status completo do menu com todas as funcionalidades e sub-funcionalidades.

### GET /api/menu/estrutura

Retorna a estrutura do menu formatada para uso no frontend, incluindo títulos, ícones e rotas.

### GET /api/menu/funcionalidade/{nome}

Verifica o status de uma funcionalidade específica.

### GET /api/menu/resumo

Gera um resumo textual das funcionalidades habilitadas.

### GET /api/menu/testes/{funcionalidade}

Verifica se os testes de uma funcionalidade devem ser executados.

## 🎨 Interface Visual

### Página de Demonstração: `/menu-dinamico`

A página `menu-dinamico.html` demonstra como usar o sistema:

- **Sidebar Dinâmica**: Menu carregado via AJAX baseado nas configurações
- **Status em Tempo Real**: Mostra quais funcionalidades estão ativas
- **Responsive Design**: Adaptável para mobile e desktop
- **Auto-refresh**: Atualização automática a cada 30 segundos

### Características da Interface

- ✅ **Menu Hierárquico**: Funcionalidades principais com sub-menus
- 🎯 **Ícones FontAwesome**: Representação visual das seções
- 📱 **Mobile-First**: Design responsivo
- 🔄 **Atualização Dinâmica**: Sem necessidade de reload da página
- 📊 **Estatísticas Visuais**: Gráficos de uso das funcionalidades

## 🧪 Controle de Testes

### Desabilitando Testes

Todos os testes estão configurados como `false`:

```properties
app.menu.detalhes-viagem-tests=false
app.menu.rota-e-mapa-tests=false
app.menu.checklist-tests=false
app.menu.diario-bordo-tests=false
app.menu.custos-tests=false
app.menu.funcionalidades-extras-tests=false
```

### Verificação de Testes

```java
// Verificar se testes devem ser executados
if (menuService.shouldRunTestsFor("detalhes")) {
    // Executar testes da funcionalidade "detalhes"
}

// Verificar se todos os testes estão habilitados
if (menuService.areAllTestsEnabledFor("rota")) {
    // Todos os testes de rota estão ativos
}
```

## 🔄 Fluxo de Funcionamento

1. **Inicialização**: MenuDeFuncionalidades carrega configurações do application.properties
2. **Integração**: FeatureFlags valida dependências entre funcionalidades
3. **Serviço**: MenuDeFuncionalidadesService fornece métodos de verificação
4. **API**: MenuController expõe endpoints REST
5. **Frontend**: JavaScript carrega menu dinamicamente via AJAX
6. **Renderização**: Interface mostra apenas funcionalidades habilitadas

## 📈 Benefícios do Sistema

- ✅ **Flexibilidade**: Controle granular de funcionalidades
- 🚀 **Performance**: Carregamento apenas do necessário
- 🔧 **Manutenibilidade**: Configuração centralizada
- 🧪 **Testabilidade**: Controle independente de testes
- 📱 **UX Melhorada**: Interface limpa e focada
- 🔄 **Atualizações Dinâmicas**: Mudanças sem restart

## 🎯 Casos de Uso

### Desenvolvimento Incremental

```properties
# Habilitar apenas funcionalidades prontas
app.menu.detalhes-viagem=true
app.menu.rota-e-mapa=false  # Em desenvolvimento
app.menu.checklist=true
```

### Ambiente de Produção

```properties
# Todas as funcionalidades estáveis
app.menu.detalhes-viagem=true
app.menu.rota-e-mapa=true
app.menu.checklist=true
app.menu.diario-bordo=true
app.menu.custos=true
```

### Testes A/B

```properties
# Testar diferentes combinações
app.menu.funcionalidades-extras=true  # Grupo A
app.menu.funcionalidades-extras=false # Grupo B
```

## 🔍 Monitoramento

O sistema fornece métricas automáticas:

- Número total de funcionalidades habilitadas
- Status individual de cada funcionalidade
- Relatórios de uso por categoria
- Estatísticas de acesso via logs

---

## 📞 Suporte

Para dúvidas sobre o sistema de menu dinâmico:

1. Consulte esta documentação
2. Verifique os logs da aplicação
3. Teste os endpoints da API via Postman/curl
4. Acesse `/menu-dinamico` para visualização interativa
