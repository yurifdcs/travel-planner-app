package com.travel.features;

import com.travel.service.FeatureFlagService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

/**
 * Classe base para testes de features
 * Fornece funcionalidades comuns para verificação de feature flags
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest
public abstract class BaseFeatureTest {

    @Autowired
    protected FeatureFlagService featureFlagService;

    /**
     * Método executado antes de cada teste
     * Pode ser sobrescrito pelas classes filhas para configurações específicas
     */
    @BeforeEach
    public void setUp() {
        // Setup base - pode ser estendido pelas classes filhas
    }

    /**
     * Verifica se uma feature está habilitada antes de executar o teste
     * @param featureName Nome da feature a ser verificada
     * @return true se a feature estiver habilitada
     */
    protected boolean isFeatureEnabled(String featureName) {
        switch (featureName.toLowerCase()) {
            case "viagem": return featureFlagService.isViagemEnabled();
            case "parada": return featureFlagService.isParadaEnabled();
            case "abastecimento": return featureFlagService.isAbastecimentoEnabled();
            case "checklist": return featureFlagService.isChecklistEnabled();
            case "diariobordo": return featureFlagService.isDiarioBordoEnabled();
            case "dashboard": return featureFlagService.isDashboardEnabled();
            case "dashboardstats": return featureFlagService.isDashboardStatsEnabled();
            case "dashboardcharts": return featureFlagService.isDashboardChartsEnabled();
            case "dashboardmap": return featureFlagService.isDashboardMapEnabled();
            case "rotacalculation": return featureFlagService.isRotaCalculationEnabled();
            case "rotaoptimization": return featureFlagService.isRotaOptimizationEnabled();
            case "externalmaps": return featureFlagService.isExternalMapsEnabled();
            case "reports": return featureFlagService.isReportsEnabled();
            case "dataexport": return featureFlagService.isDataExportEnabled();
            case "dataimport": return featureFlagService.isDataImportEnabled();
            case "notifications": return featureFlagService.isNotificationsEnabled();
            case "offlinemode": return featureFlagService.isOfflineModeEnabled();
            case "betafeatures": return featureFlagService.isBetaFeaturesEnabled();
            case "aifeatures": return featureFlagService.isAiFeaturesEnabled();
            case "externalapi": return featureFlagService.isExternalApiEnabled();
            default: return false;
        }
    }

    /**
     * Executa um teste somente se a feature estiver habilitada
     * @param featureName Nome da feature
     * @param testRunnable Código do teste a ser executado
     */
    protected void runTestIfFeatureEnabled(String featureName, Runnable testRunnable) {
        if (isFeatureEnabled(featureName)) {
            testRunnable.run();
        } else {
            System.out.println("⏭️  Teste pulado - Feature '" + featureName + "' desabilitada");
        }
    }

    /**
     * Verifica se os testes de uma feature específica devem ser executados
     * Baseado nas configurações de feature flags para testes
     */
    protected boolean shouldRunTests(String featureName) {
        // A implementação específica será feita nas classes filhas
        return true;
    }
}