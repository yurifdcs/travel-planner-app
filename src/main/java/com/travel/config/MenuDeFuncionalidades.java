package com.travel.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Menu de Funcionalidades - Controla quais funcionalidades aparecem no site
 * Baseado no sistema de Feature Flags para exibição dinâmica do menu lateral
 */
@Component
@ConfigurationProperties(prefix = "app.menu")
public class MenuDeFuncionalidades {

    @Autowired
    private FeatureFlags featureFlags;

    // ========================================
    // 📋 DETALHES DA VIAGEM
    // ========================================
    
    /**
     * Controla se a seção "Detalhes" aparece no menu
     * Inclui: Informações gerais, origem, destino, datas
     */
    private boolean detalhesViagem = true;
    
    /**
     * Controla se os testes da seção Detalhes devem ser executados
     */
    private boolean detalhesViagemTests = false;

    // Sub-funcionalidades dos Detalhes
    private DetalhesConfig detalhes = new DetalhesConfig();

    public static class DetalhesConfig {
        private boolean informacoesBasicas = true;        // Origem, destino, datas
        private boolean informacoesBasicasTests = false;
        
        private boolean dadosVeiculo = true;              // Consumo, tipo combustível
        private boolean dadosVeiculoTests = false;
        
        private boolean estimativasCusto = true;          // Cálculos de custos
        private boolean estimativasCustoTests = false;

        // Getters e Setters
        public boolean isInformacoesBasicas() { return informacoesBasicas; }
        public void setInformacoesBasicas(boolean informacoesBasicas) { this.informacoesBasicas = informacoesBasicas; }
        
        public boolean isInformacoesBasicasTests() { return informacoesBasicasTests; }
        public void setInformacoesBasicasTests(boolean informacoesBasicasTests) { this.informacoesBasicasTests = informacoesBasicasTests; }
        
        public boolean isDadosVeiculo() { return dadosVeiculo; }
        public void setDadosVeiculo(boolean dadosVeiculo) { this.dadosVeiculo = dadosVeiculo; }
        
        public boolean isDadosVeiculoTests() { return dadosVeiculoTests; }
        public void setDadosVeiculoTests(boolean dadosVeiculoTests) { this.dadosVeiculoTests = dadosVeiculoTests; }
        
        public boolean isEstimativasCusto() { return estimativasCusto; }
        public void setEstimativasCusto(boolean estimativasCusto) { this.estimativasCusto = estimativasCusto; }
        
        public boolean isEstimativasCustoTests() { return estimativasCustoTests; }
        public void setEstimativasCustoTests(boolean estimativasCustoTests) { this.estimativasCustoTests = estimativasCustoTests; }
    }

    // ========================================
    // 🗺️ ROTA E MAPA
    // ========================================
    
    /**
     * Controla se a seção "Rota e Mapa" aparece no menu
     * Inclui: Cálculo de rota, mapas, paradas planejadas
     */
    private boolean rotaEMapa = true;
    
    /**
     * Controla se os testes da seção Rota e Mapa devem ser executados
     */
    private boolean rotaEMapaTests = false;

    // Sub-funcionalidades de Rota e Mapa
    private RotaMapaConfig rotaMapa = new RotaMapaConfig();

    public static class RotaMapaConfig {
        private boolean calculoRota = true;               // Baseado em featureFlags.rotaCalculation
        private boolean calculoRotaTests = false;
        
        private boolean otimizacaoRota = true;            // Baseado em featureFlags.rotaOptimization
        private boolean otimizacaoRotaTests = false;
        
        private boolean mapasExternos = true;             // Baseado em featureFlags.externalMapsIntegration
        private boolean mapasExternosTests = false;
        
        private boolean paradasPlanejadas = true;         // Baseado em featureFlags.paradaModule
        private boolean paradasPlanejadasTests = false;

        // Getters e Setters
        public boolean isCalculoRota() { return calculoRota; }
        public void setCalculoRota(boolean calculoRota) { this.calculoRota = calculoRota; }
        
        public boolean isCalculoRotaTests() { return calculoRotaTests; }
        public void setCalculoRotaTests(boolean calculoRotaTests) { this.calculoRotaTests = calculoRotaTests; }
        
        public boolean isOtimizacaoRota() { return otimizacaoRota; }
        public void setOtimizacaoRota(boolean otimizacaoRota) { this.otimizacaoRota = otimizacaoRota; }
        
        public boolean isOtimizacaoRotaTests() { return otimizacaoRotaTests; }
        public void setOtimizacaoRotaTests(boolean otimizacaoRotaTests) { this.otimizacaoRotaTests = otimizacaoRotaTests; }
        
        public boolean isMapasExternos() { return mapasExternos; }
        public void setMapasExternos(boolean mapasExternos) { this.mapasExternos = mapasExternos; }
        
        public boolean isMapasExternosTests() { return mapasExternosTests; }
        public void setMapasExternosTests(boolean mapasExternosTests) { this.mapasExternosTests = mapasExternosTests; }
        
        public boolean isParadasPlanejadas() { return paradasPlanejadas; }
        public void setParadasPlanejadas(boolean paradasPlanejadas) { this.paradasPlanejadas = paradasPlanejadas; }
        
        public boolean isParadasPlanejadasTests() { return paradasPlanejadasTests; }
        public void setParadasPlanejadasTests(boolean paradasPlanejadasTests) { this.paradasPlanejadasTests = paradasPlanejadasTests; }
    }

    // ========================================
    // ✅ CHECKLIST
    // ========================================
    
    /**
     * Controla se a seção "Checklist" aparece no menu
     * Inclui: Lista de tarefas, preparativos, documentos
     */
    private boolean checklist = true;
    
    /**
     * Controla se os testes da seção Checklist devem ser executados
     */
    private boolean checklistTests = false;

    // Sub-funcionalidades do Checklist
    private ChecklistConfig checklistConfig = new ChecklistConfig();

    public static class ChecklistConfig {
        private boolean tarefasPreparacao = true;         // Baseado em featureFlags.checklistModule
        private boolean tarefasPreparacaoTests = false;
        
        private boolean documentosNecessarios = true;     // Documentos para viagem
        private boolean documentosNecessariosTests = false;
        
        private boolean equipamentos = true;              // Lista de equipamentos
        private boolean equipamentosTests = false;
        
        private boolean financeiro = true;                // Preparativos financeiros
        private boolean financeiroTests = false;

        // Getters e Setters
        public boolean isTarefasPreparacao() { return tarefasPreparacao; }
        public void setTarefasPreparacao(boolean tarefasPreparacao) { this.tarefasPreparacao = tarefasPreparacao; }
        
        public boolean isTarefasPreparacaoTests() { return tarefasPreparacaoTests; }
        public void setTarefasPreparacaoTests(boolean tarefasPreparacaoTests) { this.tarefasPreparacaoTests = tarefasPreparacaoTests; }
        
        public boolean isDocumentosNecessarios() { return documentosNecessarios; }
        public void setDocumentosNecessarios(boolean documentosNecessarios) { this.documentosNecessarios = documentosNecessarios; }
        
        public boolean isDocumentosNecessariosTests() { return documentosNecessariosTests; }
        public void setDocumentosNecessariosTests(boolean documentosNecessariosTests) { this.documentosNecessariosTests = documentosNecessariosTests; }
        
        public boolean isEquipamentos() { return equipamentos; }
        public void setEquipamentos(boolean equipamentos) { this.equipamentos = equipamentos; }
        
        public boolean isEquipamentosTests() { return equipamentosTests; }
        public void setEquipamentosTests(boolean equipamentosTests) { this.equipamentosTests = equipamentosTests; }
        
        public boolean isFinanceiro() { return financeiro; }
        public void setFinanceiro(boolean financeiro) { this.financeiro = financeiro; }
        
        public boolean isFinanceiroTests() { return financeiroTests; }
        public void setFinanceiroTests(boolean financeiroTests) { this.financeiroTests = financeiroTests; }
    }

    // ========================================
    // 📖 DIÁRIO DE BORDO
    // ========================================
    
    /**
     * Controla se a seção "Diário de Bordo" aparece no menu
     * Inclui: Registro da viagem, fotos, observações
     */
    private boolean diarioBordo = true;
    
    /**
     * Controla se os testes da seção Diário de Bordo devem ser executados
     */
    private boolean diarioBordoTests = false;

    // Sub-funcionalidades do Diário de Bordo
    private DiarioBordoConfig diarioBordoConfig = new DiarioBordoConfig();

    public static class DiarioBordoConfig {
        private boolean registrosViagem = true;           // Baseado em featureFlags.diarioBordoModule
        private boolean registrosViagemTests = false;
        
        private boolean condicaoEstrada = true;           // Condições de estrada/trânsito
        private boolean condicaoEstradaTests = false;
        
        private boolean condicaoClima = true;             // Condições climáticas
        private boolean condicaoClimaTests = false;
        
        private boolean localizacaoGPS = true;            // Localização GPS automática
        private boolean localizacaoGPSTests = false;

        // Getters e Setters
        public boolean isRegistrosViagem() { return registrosViagem; }
        public void setRegistrosViagem(boolean registrosViagem) { this.registrosViagem = registrosViagem; }
        
        public boolean isRegistrosViagemTests() { return registrosViagemTests; }
        public void setRegistrosViagemTests(boolean registrosViagemTests) { this.registrosViagemTests = registrosViagemTests; }
        
        public boolean isCondicaoEstrada() { return condicaoEstrada; }
        public void setCondicaoEstrada(boolean condicaoEstrada) { this.condicaoEstrada = condicaoEstrada; }
        
        public boolean isCondicaoEstradaTests() { return condicaoEstradaTests; }
        public void setCondicaoEstradaTests(boolean condicaoEstradaTests) { this.condicaoEstradaTests = condicaoEstradaTests; }
        
        public boolean isCondicaoClima() { return condicaoClima; }
        public void setCondicaoClima(boolean condicaoClima) { this.condicaoClima = condicaoClima; }
        
        public boolean isCondicaoClimaTests() { return condicaoClimaTests; }
        public void setCondicaoClimaTests(boolean condicaoClimaTests) { this.condicaoClimaTests = condicaoClimaTests; }
        
        public boolean isLocalizacaoGPS() { return localizacaoGPS; }
        public void setLocalizacaoGPS(boolean localizacaoGPS) { this.localizacaoGPS = localizacaoGPS; }
        
        public boolean isLocalizacaoGPSTests() { return localizacaoGPSTests; }
        public void setLocalizacaoGPSTests(boolean localizacaoGPSTests) { this.localizacaoGPSTests = localizacaoGPSTests; }
    }

    // ========================================
    // 💰 CUSTOS
    // ========================================
    
    /**
     * Controla se a seção "Custos" aparece no menu
     * Inclui: Controle de gastos, abastecimentos, relatórios
     */
    private boolean custos = true;
    
    /**
     * Controla se os testes da seção Custos devem ser executados
     */
    private boolean custosTests = false;

    // Sub-funcionalidades dos Custos
    private CustosConfig custosConfig = new CustosConfig();

    public static class CustosConfig {
        private boolean abastecimentos = true;            // Baseado em featureFlags.abastecimentoModule
        private boolean abastecimentosTests = false;
        
        private boolean controleGastos = true;            // Controle geral de gastos
        private boolean controleGastosTests = false;
        
        private boolean relatorioFinanceiro = true;       // Baseado em featureFlags.reports
        private boolean relatorioFinanceiroTests = false;
        
        private boolean exportacaoDados = true;           // Baseado em featureFlags.dataExport
        private boolean exportacaoDadosTests = false;

        // Getters e Setters
        public boolean isAbastecimentos() { return abastecimentos; }
        public void setAbastecimentos(boolean abastecimentos) { this.abastecimentos = abastecimentos; }
        
        public boolean isAbastecimentosTests() { return abastecimentosTests; }
        public void setAbastecimentosTests(boolean abastecimentosTests) { this.abastecimentosTests = abastecimentosTests; }
        
        public boolean isControleGastos() { return controleGastos; }
        public void setControleGastos(boolean controleGastos) { this.controleGastos = controleGastos; }
        
        public boolean isControleGastosTests() { return controleGastosTests; }
        public void setControleGastosTests(boolean controleGastosTests) { this.controleGastosTests = controleGastosTests; }
        
        public boolean isRelatorioFinanceiro() { return relatorioFinanceiro; }
        public void setRelatorioFinanceiro(boolean relatorioFinanceiro) { this.relatorioFinanceiro = relatorioFinanceiro; }
        
        public boolean isRelatorioFinanceiroTests() { return relatorioFinanceiroTests; }
        public void setRelatorioFinanceiroTests(boolean relatorioFinanceiroTests) { this.relatorioFinanceiroTests = relatorioFinanceiroTests; }
        
        public boolean isExportacaoDados() { return exportacaoDados; }
        public void setExportacaoDados(boolean exportacaoDados) { this.exportacaoDados = exportacaoDados; }
        
        public boolean isExportacaoDadosTests() { return exportacaoDadosTests; }
        public void setExportacaoDadosTests(boolean exportacaoDadosTests) { this.exportacaoDadosTests = exportacaoDadosTests; }
    }

    // ========================================
    // 📊 FUNCIONALIDADES EXTRAS (Dashboard)
    // ========================================
    
    /**
     * Controla se funcionalidades extras aparecem no menu (Dashboard, Estatísticas)
     */
    private boolean funcionalidadesExtras = true;
    
    /**
     * Controla se os testes das funcionalidades extras devem ser executados
     */
    private boolean funcionalidadesExtrasTests = false;

    // Sub-funcionalidades Extras
    private ExtrasConfig extrasConfig = new ExtrasConfig();

    public static class ExtrasConfig {
        private boolean dashboard = true;                  // Baseado em featureFlags.dashboard
        private boolean dashboardTests = false;
        
        private boolean estatisticas = true;              // Baseado em featureFlags.dashboardStats
        private boolean estatisticasTests = false;
        
        private boolean graficos = true;                  // Baseado em featureFlags.dashboardCharts
        private boolean graficosTests = false;
        
        private boolean notificacoes = true;              // Baseado em featureFlags.notifications
        private boolean notificacoesTests = false;

        // Getters e Setters
        public boolean isDashboard() { return dashboard; }
        public void setDashboard(boolean dashboard) { this.dashboard = dashboard; }
        
        public boolean isDashboardTests() { return dashboardTests; }
        public void setDashboardTests(boolean dashboardTests) { this.dashboardTests = dashboardTests; }
        
        public boolean isEstatisticas() { return estatisticas; }
        public void setEstatisticas(boolean estatisticas) { this.estatisticas = estatisticas; }
        
        public boolean isEstatisticasTests() { return estatisticasTests; }
        public void setEstatisticasTests(boolean estatisticasTests) { this.estatisticasTests = estatisticasTests; }
        
        public boolean isGraficos() { return graficos; }
        public void setGraficos(boolean graficos) { this.graficos = graficos; }
        
        public boolean isGraficosTests() { return graficosTests; }
        public void setGraficosTests(boolean graficosTests) { this.graficosTests = graficosTests; }
        
        public boolean isNotificacoes() { return notificacoes; }
        public void setNotificacoes(boolean notificacoes) { this.notificacoes = notificacoes; }
        
        public boolean isNotificacoesTests() { return notificacoesTests; }
        public void setNotificacoesTests(boolean notificacoesTests) { this.notificacoesTests = notificacoesTests; }
    }

    // ========================================
    // GETTERS E SETTERS PRINCIPAIS
    // ========================================

    public boolean isDetalhesViagem() {
        return detalhesViagem && featureFlags.isViagemModule();
    }

    public void setDetalhesViagem(boolean detalhesViagem) {
        this.detalhesViagem = detalhesViagem;
    }

    public boolean isDetalhesViagemTests() {
        return detalhesViagemTests;
    }

    public void setDetalhesViagemTests(boolean detalhesViagemTests) {
        this.detalhesViagemTests = detalhesViagemTests;
    }

    public boolean isRotaEMapa() {
        return rotaEMapa && (featureFlags.isRotaCalculation() || featureFlags.isExternalMapsIntegration());
    }

    public void setRotaEMapa(boolean rotaEMapa) {
        this.rotaEMapa = rotaEMapa;
    }

    public boolean isRotaEMapaTests() {
        return rotaEMapaTests;
    }

    public void setRotaEMapaTests(boolean rotaEMapaTests) {
        this.rotaEMapaTests = rotaEMapaTests;
    }

    public boolean isChecklist() {
        return checklist && featureFlags.isChecklistModule();
    }

    public void setChecklist(boolean checklist) {
        this.checklist = checklist;
    }

    public boolean isChecklistTests() {
        return checklistTests;
    }

    public void setChecklistTests(boolean checklistTests) {
        this.checklistTests = checklistTests;
    }

    public boolean isDiarioBordo() {
        return diarioBordo && featureFlags.isDiarioBordoModule();
    }

    public void setDiarioBordo(boolean diarioBordo) {
        this.diarioBordo = diarioBordo;
    }

    public boolean isDiarioBordoTests() {
        return diarioBordoTests;
    }

    public void setDiarioBordoTests(boolean diarioBordoTests) {
        this.diarioBordoTests = diarioBordoTests;
    }

    public boolean isCustos() {
        return custos && (featureFlags.isAbastecimentoModule() || featureFlags.isReports());
    }

    public void setCustos(boolean custos) {
        this.custos = custos;
    }

    public boolean isCustosTests() {
        return custosTests;
    }

    public void setCustosTests(boolean custosTests) {
        this.custosTests = custosTests;
    }

    public boolean isFuncionalidadesExtras() {
        return funcionalidadesExtras && featureFlags.isDashboard();
    }

    public void setFuncionalidadesExtras(boolean funcionalidadesExtras) {
        this.funcionalidadesExtras = funcionalidadesExtras;
    }

    public boolean isFuncionalidadesExtrasTests() {
        return funcionalidadesExtrasTests;
    }

    public void setFuncionalidadesExtrasTests(boolean funcionalidadesExtrasTests) {
        this.funcionalidadesExtrasTests = funcionalidadesExtrasTests;
    }

    // Getters para as configurações aninhadas
    public DetalhesConfig getDetalhes() {
        return detalhes;
    }

    public void setDetalhes(DetalhesConfig detalhes) {
        this.detalhes = detalhes;
    }

    public RotaMapaConfig getRotaMapa() {
        return rotaMapa;
    }

    public void setRotaMapa(RotaMapaConfig rotaMapa) {
        this.rotaMapa = rotaMapa;
    }

    public ChecklistConfig getChecklistConfig() {
        return checklistConfig;
    }

    public void setChecklistConfig(ChecklistConfig checklistConfig) {
        this.checklistConfig = checklistConfig;
    }

    public DiarioBordoConfig getDiarioBordoConfig() {
        return diarioBordoConfig;
    }

    public void setDiarioBordoConfig(DiarioBordoConfig diarioBordoConfig) {
        this.diarioBordoConfig = diarioBordoConfig;
    }

    public CustosConfig getCustosConfig() {
        return custosConfig;
    }

    public void setCustosConfig(CustosConfig custosConfig) {
        this.custosConfig = custosConfig;
    }

    public ExtrasConfig getExtrasConfig() {
        return extrasConfig;
    }

    public void setExtrasConfig(ExtrasConfig extrasConfig) {
        this.extrasConfig = extrasConfig;
    }

    // ========================================
    // MÉTODOS UTILITÁRIOS
    // ========================================

    /**
     * Verifica se pelo menos uma funcionalidade do menu está habilitada
     */
    public boolean hasAnyMenuEnabled() {
        return isDetalhesViagem() || isRotaEMapa() || isChecklist() || 
               isDiarioBordo() || isCustos() || isFuncionalidadesExtras();
    }

    /**
     * Conta quantas funcionalidades principais estão habilitadas
     */
    public int countEnabledFeatures() {
        int count = 0;
        if (isDetalhesViagem()) count++;
        if (isRotaEMapa()) count++;
        if (isChecklist()) count++;
        if (isDiarioBordo()) count++;
        if (isCustos()) count++;
        if (isFuncionalidadesExtras()) count++;
        return count;
    }

    /**
     * Verifica se todos os testes de uma funcionalidade específica estão habilitados
     */
    public boolean areAllTestsEnabledFor(String funcionalidade) {
        switch (funcionalidade.toLowerCase()) {
            case "detalhes":
                return isDetalhesViagemTests() && 
                       detalhes.isInformacoesBasicasTests() && 
                       detalhes.isDadosVeiculoTests() && 
                       detalhes.isEstimativasCustoTests();
            case "rota":
                return isRotaEMapaTests() && 
                       rotaMapa.isCalculoRotaTests() && 
                       rotaMapa.isOtimizacaoRotaTests() && 
                       rotaMapa.isMapasExternosTests();
            case "checklist":
                return isChecklistTests() && 
                       checklistConfig.isTarefasPreparacaoTests() && 
                       checklistConfig.isDocumentosNecessariosTests();
            case "diario":
                return isDiarioBordoTests() && 
                       diarioBordoConfig.isRegistrosViagemTests() && 
                       diarioBordoConfig.isCondicaoEstradaTests();
            case "custos":
                return isCustosTests() && 
                       custosConfig.isAbastecimentosTests() && 
                       custosConfig.isControleGastosTests();
            default:
                return false;
        }
    }
}