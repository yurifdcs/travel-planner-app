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
     * Controla se o módulo de paradas está habilitado
     */
    private boolean paradaModule = true;
    
    /**
     * Controla se o módulo de abastecimento está habilitado
     */
    private boolean abastecimentoModule = true;
    
    /**
     * Controla se o módulo de checklist está habilitado
     */
    private boolean checklistModule = true;
    
    /**
     * Controla se o módulo de diário de bordo está habilitado
     */
    private boolean diarioBordoModule = true;

    // ========================================
    // FUNCIONALIDADES DO DASHBOARD
    // ========================================
    
    /**
     * Controla se o dashboard principal está habilitado
     */
    private boolean dashboard = true;
    
    /**
     * Controla se as estatísticas no dashboard estão habilitadas
     */
    private boolean dashboardStats = true;
    
    /**
     * Controla se os gráficos no dashboard estão habilitados
     */
    private boolean dashboardCharts = true;
    
    /**
     * Controla se o mapa no dashboard está habilitado
     */
    private boolean dashboardMap = true;

    // ========================================
    // FUNCIONALIDADES DE ROTA
    // ========================================
    
    /**
     * Controla se o cálculo de rota está habilitado
     */
    private boolean rotaCalculation = true;
    
    /**
     * Controla se a otimização de rota está habilitada
     */
    private boolean rotaOptimization = true;
    
    /**
     * Controla se a integração com mapas externos está habilitada
     */
    private boolean externalMapsIntegration = true;

    // ========================================
    // FUNCIONALIDADES AVANÇADAS
    // ========================================
    
    /**
     * Controla se relatórios estão habilitados
     */
    private boolean reports = true;
    
    /**
     * Controla se exportação de dados está habilitada
     */
    private boolean dataExport = true;
    
    /**
     * Controla se importação de dados está habilitada
     */
    private boolean dataImport = false;
    
    /**
     * Controla se notificações estão habilitadas
     */
    private boolean notifications = true;
    
    /**
     * Controla se o modo offline está habilitado
     */
    private boolean offlineMode = false;

    // ========================================
    // FUNCIONALIDADES EXPERIMENTAIS
    // ========================================
    
    /**
     * Controla se funcionalidades beta estão habilitadas
     */
    private boolean betaFeatures = false;
    
    /**
     * Controla se AI/ML features estão habilitadas
     */
    private boolean aiFeatures = false;
    
    /**
     * Controla se integração com APIs externas está habilitada
     */
    private boolean externalApiIntegration = false;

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
}