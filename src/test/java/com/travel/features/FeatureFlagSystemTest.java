package com.travel.features;

import com.travel.service.FeatureFlagService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para verificar o funcionamento do sistema de Feature Flags
 */
@SpringBootTest
@DisplayName("🎛️ Testes do Sistema de Feature Flags")
public class FeatureFlagSystemTest {

    @Autowired
    private FeatureFlagService featureFlagService;

    @Test
    @DisplayName("✅ Deve verificar se todas as features principais estão configuradas")
    public void deveVerificarFeaturesPrincipaisConfiguradas() {
        // Act & Assert - Módulos principais
        assertNotNull(featureFlagService.isViagemEnabled());
        assertNotNull(featureFlagService.isParadaEnabled());
        assertNotNull(featureFlagService.isAbastecimentoEnabled());
        assertNotNull(featureFlagService.isChecklistEnabled());
        assertNotNull(featureFlagService.isDiarioBordoEnabled());

        // Dashboard
        assertNotNull(featureFlagService.isDashboardEnabled());
        assertNotNull(featureFlagService.isDashboardStatsEnabled());
        assertNotNull(featureFlagService.isDashboardChartsEnabled());
        assertNotNull(featureFlagService.isDashboardMapEnabled());

        // Rota
        assertNotNull(featureFlagService.isRotaCalculationEnabled());
        assertNotNull(featureFlagService.isRotaOptimizationEnabled());
        assertNotNull(featureFlagService.isExternalMapsEnabled());

        // Avançadas
        assertNotNull(featureFlagService.isReportsEnabled());
        assertNotNull(featureFlagService.isDataExportEnabled());
        assertNotNull(featureFlagService.isDataImportEnabled());
        assertNotNull(featureFlagService.isNotificationsEnabled());
        assertNotNull(featureFlagService.isOfflineModeEnabled());

        // Experimentais
        assertNotNull(featureFlagService.isBetaFeaturesEnabled());
        assertNotNull(featureFlagService.isAiFeaturesEnabled());
        assertNotNull(featureFlagService.isExternalApiEnabled());

        System.out.println("✅ Todas as feature flags estão configuradas corretamente!");
    }

    @Test
    @DisplayName("✅ Deve validar features habilitadas por padrão")
    public void deveValidarFeaturesHabilitadasPorPadrao() {
        // Features que devem estar habilitadas por padrão
        assertTrue(featureFlagService.isViagemEnabled(), "Módulo de viagem deve estar habilitado");
        assertTrue(featureFlagService.isParadaEnabled(), "Módulo de parada deve estar habilitado");
        assertTrue(featureFlagService.isDashboardEnabled(), "Dashboard deve estar habilitado");
        assertTrue(featureFlagService.isReportsEnabled(), "Relatórios devem estar habilitados");

        System.out.println("✅ Features principais estão habilitadas por padrão!");
    }

    @Test
    @DisplayName("✅ Deve validar features experimentais desabilitadas por padrão")
    public void deveValidarFeaturesExperimentaisDesabilitadas() {
        // Features experimentais que devem estar desabilitadas por padrão
        assertFalse(featureFlagService.isBetaFeaturesEnabled(), "Features beta devem estar desabilitadas");
        assertFalse(featureFlagService.isAiFeaturesEnabled(), "Features de IA devem estar desabilitadas");
        assertFalse(featureFlagService.isExternalApiEnabled(), "API externa deve estar desabilitada");
        assertFalse(featureFlagService.isDataImportEnabled(), "Importação de dados deve estar desabilitada");
        assertFalse(featureFlagService.isOfflineModeEnabled(), "Modo offline deve estar desabilitado");

        System.out.println("✅ Features experimentais estão desabilitadas por padrão!");
    }

    @Test
    @DisplayName("✅ Deve verificar dependências entre features")
    public void deveVerificarDependenciasEntreFeatures() {
        // Dashboard Stats só deve funcionar se Dashboard estiver habilitado
        if (featureFlagService.isDashboardStatsEnabled()) {
            assertTrue(featureFlagService.isDashboardEnabled(), 
                "Dashboard Stats requer Dashboard habilitado");
        }

        // Dashboard Charts só deve funcionar se Dashboard estiver habilitado
        if (featureFlagService.isDashboardChartsEnabled()) {
            assertTrue(featureFlagService.isDashboardEnabled(), 
                "Dashboard Charts requer Dashboard habilitado");
        }

        // Dashboard Map só deve funcionar se Dashboard estiver habilitado
        if (featureFlagService.isDashboardMapEnabled()) {
            assertTrue(featureFlagService.isDashboardEnabled(), 
                "Dashboard Map requer Dashboard habilitado");
        }

        System.out.println("✅ Dependências entre features estão corretas!");
    }

    @Test
    @DisplayName("✅ Deve gerar status completo das features")
    public void deveGerarStatusCompletoFeatures() {
        // Act
        String status = featureFlagService.getFeatureStatus();

        // Assert
        assertNotNull(status);
        assertFalse(status.trim().isEmpty());
        assertTrue(status.contains("STATUS DAS FUNCIONALIDADES"));
        assertTrue(status.contains("MÓDULOS PRINCIPAIS"));
        assertTrue(status.contains("DASHBOARD"));
        assertTrue(status.contains("ROTA E MAPAS"));
        assertTrue(status.contains("FUNCIONALIDADES AVANÇADAS"));
        assertTrue(status.contains("FUNCIONALIDADES EXPERIMENTAIS"));

        System.out.println("✅ Status das features gerado com sucesso!");
        System.out.println("\n" + status);
    }

    @Test
    @DisplayName("✅ Deve verificar pelo menos um módulo principal habilitado")
    public void deveVerificarPeloMenosUmModuloPrincipalHabilitado() {
        // Act
        boolean algumModuloHabilitado = featureFlagService.isAnyMainModuleEnabled();

        // Assert
        assertTrue(algumModuloHabilitado, "Pelo menos um módulo principal deve estar habilitado");

        System.out.println("✅ Pelo menos um módulo principal está habilitado!");
    }

    @Test
    @DisplayName("📊 Deve mostrar resumo de features por categoria")
    public void deveMostrarResumoFeaturesPorCategoria() {
        System.out.println("\n🎛️ === RESUMO DAS FEATURE FLAGS ===");
        
        // Módulos Principais
        System.out.println("\n--- MÓDULOS PRINCIPAIS ---");
        System.out.println("Viagem: " + (featureFlagService.isViagemEnabled() ? "✅" : "❌"));
        System.out.println("Parada: " + (featureFlagService.isParadaEnabled() ? "✅" : "❌"));
        System.out.println("Abastecimento: " + (featureFlagService.isAbastecimentoEnabled() ? "✅" : "❌"));
        System.out.println("Checklist: " + (featureFlagService.isChecklistEnabled() ? "✅" : "❌"));
        System.out.println("Diário de Bordo: " + (featureFlagService.isDiarioBordoEnabled() ? "✅" : "❌"));

        // Dashboard
        System.out.println("\n--- DASHBOARD ---");
        System.out.println("Dashboard: " + (featureFlagService.isDashboardEnabled() ? "✅" : "❌"));
        System.out.println("Estatísticas: " + (featureFlagService.isDashboardStatsEnabled() ? "✅" : "❌"));
        System.out.println("Gráficos: " + (featureFlagService.isDashboardChartsEnabled() ? "✅" : "❌"));
        System.out.println("Mapa: " + (featureFlagService.isDashboardMapEnabled() ? "✅" : "❌"));

        // Experimentais
        System.out.println("\n--- EXPERIMENTAIS ---");
        System.out.println("Beta Features: " + (featureFlagService.isBetaFeaturesEnabled() ? "✅" : "❌"));
        System.out.println("IA/ML: " + (featureFlagService.isAiFeaturesEnabled() ? "✅" : "❌"));
        System.out.println("APIs Externas: " + (featureFlagService.isExternalApiEnabled() ? "✅" : "❌"));

        System.out.println("\n✅ Resumo de features exibido com sucesso!");
    }
}