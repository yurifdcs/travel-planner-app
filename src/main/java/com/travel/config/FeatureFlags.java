package com.travel.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Configuração de Feature Flags para controlar funcionalidades da aplicação
 * Permite habilitar/desabilitar recursos sem alterar código
 */
@Component
@ConfigurationProperties(prefix = "app.features")
public class FeatureFlags {

    // ========================================
    // FUNCIONALIDADES PRINCIPAIS
    // ========================================
    
    /**
     * Controla se o módulo de viagens está habilitado
     */
    private boolean viagemModule = true;
    
    /**
     * Controla se os testes do módulo de viagens devem ser executados
     */
    private boolean viagemModuleTests = false;
    
    /**
     * Controla se o módulo de paradas está habilitado
     */
    private boolean paradaModule = true;
    
    /**
     * Controla se os testes do módulo de paradas devem ser executados
     */
    private boolean paradaModuleTests = false;
    
    /**
     * Controla se o módulo de abastecimento está habilitado
     */
    private boolean abastecimentoModule = true;
    
    /**
     * Controla se os testes do módulo de abastecimento devem ser executados
     */
    private boolean abastecimentoModuleTests = false;
    
    /**
     * Controla se o módulo de checklist está habilitado
     */
    private boolean checklistModule = true;
    
    /**
     * Controla se os testes do módulo de checklist devem ser executados
     */
    private boolean checklistModuleTests = false;
    
    /**
     * Controla se o módulo de diário de bordo está habilitado
     */
    private boolean diarioBordoModule = true;
    
    /**
     * Controla se os testes do módulo de diário de bordo devem ser executados
     */
    private boolean diarioBordoModuleTests = false;

    // ========================================
    // FUNCIONALIDADES DO DASHBOARD
    // ========================================
    
    /**
     * Controla se o dashboard principal está habilitado
     */
    private boolean dashboard = true;
    
    /**
     * Controla se os testes do dashboard devem ser executados
     */
    private boolean dashboardTests = false;
    
    /**
     * Controla se as estatísticas no dashboard estão habilitadas
     */
    private boolean dashboardStats = true;
    
    /**
     * Controla se os testes das estatísticas do dashboard devem ser executados
     */
    private boolean dashboardStatsTests = false;
    
    /**
     * Controla se os gráficos no dashboard estão habilitados
     */
    private boolean dashboardCharts = true;
    
    /**
     * Controla se os testes dos gráficos do dashboard devem ser executados
     */
    private boolean dashboardChartsTests = false;
    
    /**
     * Controla se o mapa no dashboard está habilitado
     */
    private boolean dashboardMap = true;
    
    /**
     * Controla se os testes do mapa do dashboard devem ser executados
     */
    private boolean dashboardMapTests = false;

    // ========================================
    // FUNCIONALIDADES DE ROTA
    // ========================================
    
    /**
     * Controla se o cálculo de rota está habilitado
     */
    private boolean rotaCalculation = true;
    
    /**
     * Controla se os testes de cálculo de rota devem ser executados
     */
    private boolean rotaCalculationTests = false;
    
    /**
     * Controla se a otimização de rota está habilitada
     */
    private boolean rotaOptimization = true;
    
    /**
     * Controla se os testes de otimização de rota devem ser executados
     */
    private boolean rotaOptimizationTests = false;
    
    /**
     * Controla se a integração com mapas externos está habilitada
     */
    private boolean externalMapsIntegration = true;
    
    /**
     * Controla se os testes de integração com mapas externos devem ser executados
     */
    private boolean externalMapsIntegrationTests = false;

    // ========================================
    // FUNCIONALIDADES AVANÇADAS
    // ========================================
    
    /**
     * Controla se relatórios estão habilitados
     */
    private boolean reports = true;
    
    /**
     * Controla se os testes de relatórios devem ser executados
     */
    private boolean reportsTests = false;
    
    /**
     * Controla se exportação de dados está habilitada
     */
    private boolean dataExport = true;
    
    /**
     * Controla se os testes de exportação de dados devem ser executados
     */
    private boolean dataExportTests = false;
    
    /**
     * Controla se importação de dados está habilitada
     */
    private boolean dataImport = false;
    
    /**
     * Controla se os testes de importação de dados devem ser executados
     */
    private boolean dataImportTests = false;
    
    /**
     * Controla se notificações estão habilitadas
     */
    private boolean notifications = true;
    
    /**
     * Controla se os testes de notificações devem ser executados
     */
    private boolean notificationsTests = false;
    
    /**
     * Controla se o modo offline está habilitado
     */
    private boolean offlineMode = false;
    
    /**
     * Controla se os testes do modo offline devem ser executados
     */
    private boolean offlineModeTests = false;

    // ========================================
    // FUNCIONALIDADES EXPERIMENTAIS
    // ========================================
    
    /**
     * Controla se funcionalidades beta estão habilitadas
     */
    private boolean betaFeatures = false;
    
    /**
     * Controla se os testes de funcionalidades beta devem ser executados
     */
    private boolean betaFeaturesTests = false;
    
    /**
     * Controla se AI/ML features estão habilitadas
     */
    private boolean aiFeatures = false;
    
    /**
     * Controla se os testes de AI/ML features devem ser executados
     */
    private boolean aiFeaturesTests = false;
    
    /**
     * Controla se integração com APIs externas está habilitada
     */
    private boolean externalApiIntegration = false;
    
    /**
     * Controla se os testes de integração com APIs externas devem ser executados
     */
    private boolean externalApiIntegrationTests = false;

    // ========================================
    // GETTERS E SETTERS
    // ========================================

    public boolean isViagemModule() {
        return viagemModule;
    }

    public void setViagemModule(boolean viagemModule) {
        this.viagemModule = viagemModule;
    }

    public boolean isParadaModule() {
        return paradaModule;
    }

    public void setParadaModule(boolean paradaModule) {
        this.paradaModule = paradaModule;
    }

    public boolean isAbastecimentoModule() {
        return abastecimentoModule;
    }

    public void setAbastecimentoModule(boolean abastecimentoModule) {
        this.abastecimentoModule = abastecimentoModule;
    }

    public boolean isChecklistModule() {
        return checklistModule;
    }

    public void setChecklistModule(boolean checklistModule) {
        this.checklistModule = checklistModule;
    }

    public boolean isDiarioBordoModule() {
        return diarioBordoModule;
    }

    public void setDiarioBordoModule(boolean diarioBordoModule) {
        this.diarioBordoModule = diarioBordoModule;
    }

    public boolean isDashboard() {
        return dashboard;
    }

    public void setDashboard(boolean dashboard) {
        this.dashboard = dashboard;
    }

    public boolean isDashboardStats() {
        return dashboardStats;
    }

    public void setDashboardStats(boolean dashboardStats) {
        this.dashboardStats = dashboardStats;
    }

    public boolean isDashboardCharts() {
        return dashboardCharts;
    }

    public void setDashboardCharts(boolean dashboardCharts) {
        this.dashboardCharts = dashboardCharts;
    }

    public boolean isDashboardMap() {
        return dashboardMap;
    }

    public void setDashboardMap(boolean dashboardMap) {
        this.dashboardMap = dashboardMap;
    }

    public boolean isRotaCalculation() {
        return rotaCalculation;
    }

    public void setRotaCalculation(boolean rotaCalculation) {
        this.rotaCalculation = rotaCalculation;
    }

    public boolean isRotaOptimization() {
        return rotaOptimization;
    }

    public void setRotaOptimization(boolean rotaOptimization) {
        this.rotaOptimization = rotaOptimization;
    }

    public boolean isExternalMapsIntegration() {
        return externalMapsIntegration;
    }

    public void setExternalMapsIntegration(boolean externalMapsIntegration) {
        this.externalMapsIntegration = externalMapsIntegration;
    }

    public boolean isReports() {
        return reports;
    }

    public void setReports(boolean reports) {
        this.reports = reports;
    }

    public boolean isDataExport() {
        return dataExport;
    }

    public void setDataExport(boolean dataExport) {
        this.dataExport = dataExport;
    }

    public boolean isDataImport() {
        return dataImport;
    }

    public void setDataImport(boolean dataImport) {
        this.dataImport = dataImport;
    }

    public boolean isNotifications() {
        return notifications;
    }

    public void setNotifications(boolean notifications) {
        this.notifications = notifications;
    }

    public boolean isOfflineMode() {
        return offlineMode;
    }

    public void setOfflineMode(boolean offlineMode) {
        this.offlineMode = offlineMode;
    }

    public boolean isBetaFeatures() {
        return betaFeatures;
    }

    public void setBetaFeatures(boolean betaFeatures) {
        this.betaFeatures = betaFeatures;
    }

    public boolean isAiFeatures() {
        return aiFeatures;
    }

    public void setAiFeatures(boolean aiFeatures) {
        this.aiFeatures = aiFeatures;
    }

    public boolean isExternalApiIntegration() {
        return externalApiIntegration;
    }

    public void setExternalApiIntegration(boolean externalApiIntegration) {
        this.externalApiIntegration = externalApiIntegration;
    }

    // ========================================
    // GETTERS E SETTERS PARA TESTES
    // ========================================

    public boolean isViagemModuleTests() {
        return viagemModuleTests;
    }

    public void setViagemModuleTests(boolean viagemModuleTests) {
        this.viagemModuleTests = viagemModuleTests;
    }

    public boolean isParadaModuleTests() {
        return paradaModuleTests;
    }

    public void setParadaModuleTests(boolean paradaModuleTests) {
        this.paradaModuleTests = paradaModuleTests;
    }

    public boolean isAbastecimentoModuleTests() {
        return abastecimentoModuleTests;
    }

    public void setAbastecimentoModuleTests(boolean abastecimentoModuleTests) {
        this.abastecimentoModuleTests = abastecimentoModuleTests;
    }

    public boolean isChecklistModuleTests() {
        return checklistModuleTests;
    }

    public void setChecklistModuleTests(boolean checklistModuleTests) {
        this.checklistModuleTests = checklistModuleTests;
    }

    public boolean isDiarioBordoModuleTests() {
        return diarioBordoModuleTests;
    }

    public void setDiarioBordoModuleTests(boolean diarioBordoModuleTests) {
        this.diarioBordoModuleTests = diarioBordoModuleTests;
    }

    public boolean isDashboardTests() {
        return dashboardTests;
    }

    public void setDashboardTests(boolean dashboardTests) {
        this.dashboardTests = dashboardTests;
    }

    public boolean isDashboardStatsTests() {
        return dashboardStatsTests;
    }

    public void setDashboardStatsTests(boolean dashboardStatsTests) {
        this.dashboardStatsTests = dashboardStatsTests;
    }

    public boolean isDashboardChartsTests() {
        return dashboardChartsTests;
    }

    public void setDashboardChartsTests(boolean dashboardChartsTests) {
        this.dashboardChartsTests = dashboardChartsTests;
    }

    public boolean isDashboardMapTests() {
        return dashboardMapTests;
    }

    public void setDashboardMapTests(boolean dashboardMapTests) {
        this.dashboardMapTests = dashboardMapTests;
    }

    public boolean isRotaCalculationTests() {
        return rotaCalculationTests;
    }

    public void setRotaCalculationTests(boolean rotaCalculationTests) {
        this.rotaCalculationTests = rotaCalculationTests;
    }

    public boolean isRotaOptimizationTests() {
        return rotaOptimizationTests;
    }

    public void setRotaOptimizationTests(boolean rotaOptimizationTests) {
        this.rotaOptimizationTests = rotaOptimizationTests;
    }

    public boolean isExternalMapsIntegrationTests() {
        return externalMapsIntegrationTests;
    }

    public void setExternalMapsIntegrationTests(boolean externalMapsIntegrationTests) {
        this.externalMapsIntegrationTests = externalMapsIntegrationTests;
    }

    public boolean isReportsTests() {
        return reportsTests;
    }

    public void setReportsTests(boolean reportsTests) {
        this.reportsTests = reportsTests;
    }

    public boolean isDataExportTests() {
        return dataExportTests;
    }

    public void setDataExportTests(boolean dataExportTests) {
        this.dataExportTests = dataExportTests;
    }

    public boolean isDataImportTests() {
        return dataImportTests;
    }

    public void setDataImportTests(boolean dataImportTests) {
        this.dataImportTests = dataImportTests;
    }

    public boolean isNotificationsTests() {
        return notificationsTests;
    }

    public void setNotificationsTests(boolean notificationsTests) {
        this.notificationsTests = notificationsTests;
    }

    public boolean isOfflineModeTests() {
        return offlineModeTests;
    }

    public void setOfflineModeTests(boolean offlineModeTests) {
        this.offlineModeTests = offlineModeTests;
    }

    public boolean isBetaFeaturesTests() {
        return betaFeaturesTests;
    }

    public void setBetaFeaturesTests(boolean betaFeaturesTests) {
        this.betaFeaturesTests = betaFeaturesTests;
    }

    public boolean isAiFeaturesTests() {
        return aiFeaturesTests;
    }

    public void setAiFeaturesTests(boolean aiFeaturesTests) {
        this.aiFeaturesTests = aiFeaturesTests;
    }

    public boolean isExternalApiIntegrationTests() {
        return externalApiIntegrationTests;
    }

    public void setExternalApiIntegrationTests(boolean externalApiIntegrationTests) {
        this.externalApiIntegrationTests = externalApiIntegrationTests;
    }
}