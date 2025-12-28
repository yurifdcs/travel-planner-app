package com.travel.service;

import com.travel.config.FeatureFlags;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service para gerenciar Feature Flags
 * Centraliza a lógica de verificação de funcionalidades habilitadas
 */
@Service
public class FeatureFlagService {

    @Autowired
    private FeatureFlags featureFlags;

    // ========================================
    // MÉTODOS DE VERIFICAÇÃO DE MÓDULOS
    // ========================================

    public boolean isViagemEnabled() {
        return featureFlags.isViagemModule();
    }

    public boolean isParadaEnabled() {
        return featureFlags.isParadaModule();
    }

    public boolean isAbastecimentoEnabled() {
        return featureFlags.isAbastecimentoModule();
    }

    public boolean isChecklistEnabled() {
        return featureFlags.isChecklistModule();
    }

    public boolean isDiarioBordoEnabled() {
        return featureFlags.isDiarioBordoModule();
    }

    // ========================================
    // MÉTODOS DE VERIFICAÇÃO DE DASHBOARD
    // ========================================

    public boolean isDashboardEnabled() {
        return featureFlags.isDashboard();
    }

    public boolean isDashboardStatsEnabled() {
        return featureFlags.isDashboard() && featureFlags.isDashboardStats();
    }

    public boolean isDashboardChartsEnabled() {
        return featureFlags.isDashboard() && featureFlags.isDashboardCharts();
    }

    public boolean isDashboardMapEnabled() {
        return featureFlags.isDashboard() && featureFlags.isDashboardMap();
    }

    // ========================================
    // MÉTODOS DE VERIFICAÇÃO DE ROTA
    // ========================================

    public boolean isRotaCalculationEnabled() {
        return featureFlags.isRotaCalculation();
    }

    public boolean isRotaOptimizationEnabled() {
        return featureFlags.isRotaOptimization();
    }

    public boolean isExternalMapsEnabled() {
        return featureFlags.isExternalMapsIntegration();
    }

    // ========================================
    // MÉTODOS DE VERIFICAÇÃO AVANÇADAS
    // ========================================

    public boolean isReportsEnabled() {
        return featureFlags.isReports();
    }

    public boolean isDataExportEnabled() {
        return featureFlags.isDataExport();
    }

    public boolean isDataImportEnabled() {
        return featureFlags.isDataImport();
    }

    public boolean isNotificationsEnabled() {
        return featureFlags.isNotifications();
    }

    public boolean isOfflineModeEnabled() {
        return featureFlags.isOfflineMode();
    }

    // ========================================
    // MÉTODOS DE VERIFICAÇÃO EXPERIMENTAIS
    // ========================================

    public boolean isBetaFeaturesEnabled() {
        return featureFlags.isBetaFeatures();
    }

    public boolean isAiFeaturesEnabled() {
        return featureFlags.isAiFeatures();
    }

    public boolean isExternalApiEnabled() {
        return featureFlags.isExternalApiIntegration();
    }

    // ========================================
    // MÉTODOS UTILITÁRIOS
    // ========================================

    /**
     * Verifica se todos os módulos principais estão habilitados
     */
    public boolean areAllMainModulesEnabled() {
        return isViagemEnabled() 
            && isParadaEnabled() 
            && isAbastecimentoEnabled() 
            && isChecklistEnabled() 
            && isDiarioBordoEnabled();
    }

    /**
     * Verifica se pelo menos um módulo principal está habilitado
     */
    public boolean isAnyMainModuleEnabled() {
        return isViagemEnabled() 
            || isParadaEnabled() 
            || isAbastecimentoEnabled() 
            || isChecklistEnabled() 
            || isDiarioBordoEnabled();
    }

    /**
     * Retorna uma mensagem com o status de todas as features
     */
    public String getFeatureStatus() {
        StringBuilder status = new StringBuilder();
        status.append("=== STATUS DAS FUNCIONALIDADES ===\n");
        
        status.append("\n--- MÓDULOS PRINCIPAIS ---\n");
        status.append("Viagem: ").append(isViagemEnabled() ? "✅" : "❌").append("\n");
        status.append("Parada: ").append(isParadaEnabled() ? "✅" : "❌").append("\n");
        status.append("Abastecimento: ").append(isAbastecimentoEnabled() ? "✅" : "❌").append("\n");
        status.append("Checklist: ").append(isChecklistEnabled() ? "✅" : "❌").append("\n");
        status.append("Diário de Bordo: ").append(isDiarioBordoEnabled() ? "✅" : "❌").append("\n");
        
        status.append("\n--- DASHBOARD ---\n");
        status.append("Dashboard: ").append(isDashboardEnabled() ? "✅" : "❌").append("\n");
        status.append("Estatísticas: ").append(isDashboardStatsEnabled() ? "✅" : "❌").append("\n");
        status.append("Gráficos: ").append(isDashboardChartsEnabled() ? "✅" : "❌").append("\n");
        status.append("Mapa: ").append(isDashboardMapEnabled() ? "✅" : "❌").append("\n");
        
        status.append("\n--- ROTA E MAPAS ---\n");
        status.append("Cálculo de Rota: ").append(isRotaCalculationEnabled() ? "✅" : "❌").append("\n");
        status.append("Otimização de Rota: ").append(isRotaOptimizationEnabled() ? "✅" : "❌").append("\n");
        status.append("Mapas Externos: ").append(isExternalMapsEnabled() ? "✅" : "❌").append("\n");
        
        status.append("\n--- FUNCIONALIDADES AVANÇADAS ---\n");
        status.append("Relatórios: ").append(isReportsEnabled() ? "✅" : "❌").append("\n");
        status.append("Exportar Dados: ").append(isDataExportEnabled() ? "✅" : "❌").append("\n");
        status.append("Importar Dados: ").append(isDataImportEnabled() ? "✅" : "❌").append("\n");
        status.append("Notificações: ").append(isNotificationsEnabled() ? "✅" : "❌").append("\n");
        status.append("Modo Offline: ").append(isOfflineModeEnabled() ? "✅" : "❌").append("\n");
        
        status.append("\n--- FUNCIONALIDADES EXPERIMENTAIS ---\n");
        status.append("Features Beta: ").append(isBetaFeaturesEnabled() ? "✅" : "❌").append("\n");
        status.append("IA/ML: ").append(isAiFeaturesEnabled() ? "✅" : "❌").append("\n");
        status.append("APIs Externas: ").append(isExternalApiEnabled() ? "✅" : "❌").append("\n");
        
        return status.toString();
    }
}