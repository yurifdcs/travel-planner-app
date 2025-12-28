package com.travel.controller;

import com.travel.config.FeatureFlags;
import com.travel.service.FeatureFlagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Controller para gerenciar Feature Flags via API REST
 * Permite visualizar e modificar configurações de funcionalidades
 */
@RestController
@RequestMapping("/api/features")
public class FeatureFlagController {

    @Autowired
    private FeatureFlags featureFlags;

    @Autowired
    private FeatureFlagService featureFlagService;

    /**
     * Retorna todas as feature flags atuais
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllFeatureFlags() {
        Map<String, Object> features = new HashMap<>();
        
        // Módulos principais
        Map<String, Boolean> mainModules = new HashMap<>();
        mainModules.put("viagemModule", featureFlags.isViagemModule());
        mainModules.put("paradaModule", featureFlags.isParadaModule());
        mainModules.put("abastecimentoModule", featureFlags.isAbastecimentoModule());
        mainModules.put("checklistModule", featureFlags.isChecklistModule());
        mainModules.put("diarioBordoModule", featureFlags.isDiarioBordoModule());
        features.put("mainModules", mainModules);
        
        // Dashboard
        Map<String, Boolean> dashboard = new HashMap<>();
        dashboard.put("dashboard", featureFlags.isDashboard());
        dashboard.put("dashboardStats", featureFlags.isDashboardStats());
        dashboard.put("dashboardCharts", featureFlags.isDashboardCharts());
        dashboard.put("dashboardMap", featureFlags.isDashboardMap());
        features.put("dashboard", dashboard);
        
        // Rota e mapas
        Map<String, Boolean> routing = new HashMap<>();
        routing.put("rotaCalculation", featureFlags.isRotaCalculation());
        routing.put("rotaOptimization", featureFlags.isRotaOptimization());
        routing.put("externalMapsIntegration", featureFlags.isExternalMapsIntegration());
        features.put("routing", routing);
        
        // Funcionalidades avançadas
        Map<String, Boolean> advanced = new HashMap<>();
        advanced.put("reports", featureFlags.isReports());
        advanced.put("dataExport", featureFlags.isDataExport());
        advanced.put("dataImport", featureFlags.isDataImport());
        advanced.put("notifications", featureFlags.isNotifications());
        advanced.put("offlineMode", featureFlags.isOfflineMode());
        features.put("advanced", advanced);
        
        // Funcionalidades experimentais
        Map<String, Boolean> experimental = new HashMap<>();
        experimental.put("betaFeatures", featureFlags.isBetaFeatures());
        experimental.put("aiFeatures", featureFlags.isAiFeatures());
        experimental.put("externalApiIntegration", featureFlags.isExternalApiIntegration());
        features.put("experimental", experimental);
        
        return ResponseEntity.ok(features);
    }

    /**
     * Retorna o status formatado de todas as features
     */
    @GetMapping("/status")
    public ResponseEntity<String> getFeatureStatus() {
        return ResponseEntity.ok(featureFlagService.getFeatureStatus());
    }

    /**
     * Retorna uma feature flag específica
     */
    @GetMapping("/{featureName}")
    public ResponseEntity<Map<String, Object>> getFeatureFlag(@PathVariable String featureName) {
        Map<String, Object> response = new HashMap<>();
        Boolean value = getFeatureValue(featureName);
        
        if (value != null) {
            response.put("feature", featureName);
            response.put("enabled", value);
            response.put("status", "success");
            return ResponseEntity.ok(response);
        } else {
            response.put("error", "Feature não encontrada: " + featureName);
            response.put("status", "error");
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * Atualiza uma feature flag específica
     */
    @PutMapping("/{featureName}")
    public ResponseEntity<Map<String, Object>> updateFeatureFlag(
            @PathVariable String featureName, 
            @RequestBody Map<String, Boolean> request) {
        
        Map<String, Object> response = new HashMap<>();
        Boolean enabled = request.get("enabled");
        
        if (enabled == null) {
            response.put("error", "Campo 'enabled' é obrigatório");
            response.put("status", "error");
            return ResponseEntity.badRequest().body(response);
        }
        
        boolean updated = setFeatureValue(featureName, enabled);
        
        if (updated) {
            response.put("feature", featureName);
            response.put("enabled", enabled);
            response.put("message", "Feature flag atualizada com sucesso");
            response.put("status", "success");
            return ResponseEntity.ok(response);
        } else {
            response.put("error", "Feature não encontrada: " + featureName);
            response.put("status", "error");
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * Habilita uma feature flag
     */
    @PostMapping("/{featureName}/enable")
    public ResponseEntity<Map<String, Object>> enableFeature(@PathVariable String featureName) {
        Map<String, Object> request = new HashMap<>();
        request.put("enabled", true);
        return updateFeatureFlag(featureName, Map.of("enabled", true));
    }

    /**
     * Desabilita uma feature flag
     */
    @PostMapping("/{featureName}/disable")
    public ResponseEntity<Map<String, Object>> disableFeature(@PathVariable String featureName) {
        return updateFeatureFlag(featureName, Map.of("enabled", false));
    }

    /**
     * Retorna informações sobre as features disponíveis
     */
    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> getFeatureInfo() {
        Map<String, Object> info = new HashMap<>();
        
        info.put("version", "1.0.0");
        info.put("description", "Sistema de Feature Flags para Travel Planner");
        
        Map<String, String> categories = new HashMap<>();
        categories.put("mainModules", "Módulos principais da aplicação");
        categories.put("dashboard", "Funcionalidades do dashboard");
        categories.put("routing", "Funcionalidades de rota e mapas");
        categories.put("advanced", "Funcionalidades avançadas");
        categories.put("experimental", "Funcionalidades experimentais");
        info.put("categories", categories);
        
        return ResponseEntity.ok(info);
    }

    // ========================================
    // MÉTODOS AUXILIARES
    // ========================================

    private Boolean getFeatureValue(String featureName) {
        switch (featureName.toLowerCase()) {
            case "viagemmodule": return featureFlags.isViagemModule();
            case "paradamodule": return featureFlags.isParadaModule();
            case "abastecimentomodule": return featureFlags.isAbastecimentoModule();
            case "checklistmodule": return featureFlags.isChecklistModule();
            case "diariobordomodule": return featureFlags.isDiarioBordoModule();
            case "dashboard": return featureFlags.isDashboard();
            case "dashboardstats": return featureFlags.isDashboardStats();
            case "dashboardcharts": return featureFlags.isDashboardCharts();
            case "dashboardmap": return featureFlags.isDashboardMap();
            case "rotacalculation": return featureFlags.isRotaCalculation();
            case "rotaoptimization": return featureFlags.isRotaOptimization();
            case "externalmapsintegration": return featureFlags.isExternalMapsIntegration();
            case "reports": return featureFlags.isReports();
            case "dataexport": return featureFlags.isDataExport();
            case "dataimport": return featureFlags.isDataImport();
            case "notifications": return featureFlags.isNotifications();
            case "offlinemode": return featureFlags.isOfflineMode();
            case "betafeatures": return featureFlags.isBetaFeatures();
            case "aifeatures": return featureFlags.isAiFeatures();
            case "externalapiintegration": return featureFlags.isExternalApiIntegration();
            default: return null;
        }
    }

    private boolean setFeatureValue(String featureName, boolean value) {
        switch (featureName.toLowerCase()) {
            case "viagemmodule": featureFlags.setViagemModule(value); return true;
            case "paradamodule": featureFlags.setParadaModule(value); return true;
            case "abastecimentomodule": featureFlags.setAbastecimentoModule(value); return true;
            case "checklistmodule": featureFlags.setChecklistModule(value); return true;
            case "diariobordomodule": featureFlags.setDiarioBordoModule(value); return true;
            case "dashboard": featureFlags.setDashboard(value); return true;
            case "dashboardstats": featureFlags.setDashboardStats(value); return true;
            case "dashboardcharts": featureFlags.setDashboardCharts(value); return true;
            case "dashboardmap": featureFlags.setDashboardMap(value); return true;
            case "rotacalculation": featureFlags.setRotaCalculation(value); return true;
            case "rotaoptimization": featureFlags.setRotaOptimization(value); return true;
            case "externalmapsintegration": featureFlags.setExternalMapsIntegration(value); return true;
            case "reports": featureFlags.setReports(value); return true;
            case "dataexport": featureFlags.setDataExport(value); return true;
            case "dataimport": featureFlags.setDataImport(value); return true;
            case "notifications": featureFlags.setNotifications(value); return true;
            case "offlinemode": featureFlags.setOfflineMode(value); return true;
            case "betafeatures": featureFlags.setBetaFeatures(value); return true;
            case "aifeatures": featureFlags.setAiFeatures(value); return true;
            case "externalapiintegration": featureFlags.setExternalApiIntegration(value); return true;
            default: return false;
        }
    }
}