package com.travel.service;

import com.travel.config.MenuDeFuncionalidades;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Serviço para gerenciar o Menu de Funcionalidades
 * Fornece métodos para verificar se funcionalidades devem aparecer no menu
 */
@Service
public class MenuDeFuncionalidadesService {

    @Autowired
    private MenuDeFuncionalidades menuConfig;

    // ========================================
    // VERIFICAÇÃO DE FUNCIONALIDADES PRINCIPAIS
    // ========================================

    /**
     * Verifica se a seção "Detalhes da Viagem" deve aparecer no menu
     */
    public boolean shouldShowDetalhesViagem() {
        return menuConfig.isDetalhesViagem();
    }

    /**
     * Verifica se a seção "Rota e Mapa" deve aparecer no menu
     */
    public boolean shouldShowRotaEMapa() {
        return menuConfig.isRotaEMapa();
    }

    /**
     * Verifica se a seção "Checklist" deve aparecer no menu
     */
    public boolean shouldShowChecklist() {
        return menuConfig.isChecklist();
    }

    /**
     * Verifica se a seção "Diário de Bordo" deve aparecer no menu
     */
    public boolean shouldShowDiarioBordo() {
        return menuConfig.isDiarioBordo();
    }

    /**
     * Verifica se a seção "Custos" deve aparecer no menu
     */
    public boolean shouldShowCustos() {
        return menuConfig.isCustos();
    }

    /**
     * Verifica se funcionalidades extras devem aparecer no menu
     */
    public boolean shouldShowFuncionalidadesExtras() {
        return menuConfig.isFuncionalidadesExtras();
    }

    // ========================================
    // VERIFICAÇÃO DE SUB-FUNCIONALIDADES
    // ========================================

    // Detalhes da Viagem
    public boolean shouldShowInformacoesBasicas() {
        return shouldShowDetalhesViagem() && menuConfig.getDetalhes().isInformacoesBasicas();
    }

    public boolean shouldShowDadosVeiculo() {
        return shouldShowDetalhesViagem() && menuConfig.getDetalhes().isDadosVeiculo();
    }

    public boolean shouldShowEstimativasCusto() {
        return shouldShowDetalhesViagem() && menuConfig.getDetalhes().isEstimativasCusto();
    }

    // Rota e Mapa
    public boolean shouldShowCalculoRota() {
        return shouldShowRotaEMapa() && menuConfig.getRotaMapa().isCalculoRota();
    }

    public boolean shouldShowOtimizacaoRota() {
        return shouldShowRotaEMapa() && menuConfig.getRotaMapa().isOtimizacaoRota();
    }

    public boolean shouldShowMapasExternos() {
        return shouldShowRotaEMapa() && menuConfig.getRotaMapa().isMapasExternos();
    }

    public boolean shouldShowParadasPlanejadas() {
        return shouldShowRotaEMapa() && menuConfig.getRotaMapa().isParadasPlanejadas();
    }

    // Checklist
    public boolean shouldShowTarefasPreparacao() {
        return shouldShowChecklist() && menuConfig.getChecklistConfig().isTarefasPreparacao();
    }

    public boolean shouldShowDocumentosNecessarios() {
        return shouldShowChecklist() && menuConfig.getChecklistConfig().isDocumentosNecessarios();
    }

    public boolean shouldShowEquipamentos() {
        return shouldShowChecklist() && menuConfig.getChecklistConfig().isEquipamentos();
    }

    public boolean shouldShowFinanceiro() {
        return shouldShowChecklist() && menuConfig.getChecklistConfig().isFinanceiro();
    }

    // Diário de Bordo
    public boolean shouldShowRegistrosViagem() {
        return shouldShowDiarioBordo() && menuConfig.getDiarioBordoConfig().isRegistrosViagem();
    }

    public boolean shouldShowCondicaoEstrada() {
        return shouldShowDiarioBordo() && menuConfig.getDiarioBordoConfig().isCondicaoEstrada();
    }

    public boolean shouldShowCondicaoClima() {
        return shouldShowDiarioBordo() && menuConfig.getDiarioBordoConfig().isCondicaoClima();
    }

    public boolean shouldShowLocalizacaoGPS() {
        return shouldShowDiarioBordo() && menuConfig.getDiarioBordoConfig().isLocalizacaoGPS();
    }

    // Custos
    public boolean shouldShowAbastecimentos() {
        return shouldShowCustos() && menuConfig.getCustosConfig().isAbastecimentos();
    }

    public boolean shouldShowControleGastos() {
        return shouldShowCustos() && menuConfig.getCustosConfig().isControleGastos();
    }

    public boolean shouldShowRelatorioFinanceiro() {
        return shouldShowCustos() && menuConfig.getCustosConfig().isRelatorioFinanceiro();
    }

    public boolean shouldShowExportacaoDados() {
        return shouldShowCustos() && menuConfig.getCustosConfig().isExportacaoDados();
    }

    // Funcionalidades Extras
    public boolean shouldShowDashboard() {
        return shouldShowFuncionalidadesExtras() && menuConfig.getExtrasConfig().isDashboard();
    }

    public boolean shouldShowEstatisticas() {
        return shouldShowFuncionalidadesExtras() && menuConfig.getExtrasConfig().isEstatisticas();
    }

    public boolean shouldShowGraficos() {
        return shouldShowFuncionalidadesExtras() && menuConfig.getExtrasConfig().isGraficos();
    }

    public boolean shouldShowNotificacoes() {
        return shouldShowFuncionalidadesExtras() && menuConfig.getExtrasConfig().isNotificacoes();
    }

    // ========================================
    // CONTROLE DE TESTES
    // ========================================

    /**
     * Verifica se os testes de uma funcionalidade específica devem ser executados
     */
    public boolean shouldRunTestsFor(String funcionalidade) {
        switch (funcionalidade.toLowerCase()) {
            case "detalhes":
            case "detalhes-viagem":
                return menuConfig.isDetalhesViagemTests();
            case "rota":
            case "rota-e-mapa":
                return menuConfig.isRotaEMapaTests();
            case "checklist":
                return menuConfig.isChecklistTests();
            case "diario":
            case "diario-bordo":
                return menuConfig.isDiarioBordoTests();
            case "custos":
                return menuConfig.isCustosTests();
            case "extras":
            case "funcionalidades-extras":
                return menuConfig.isFuncionalidadesExtrasTests();
            default:
                return false;
        }
    }

    /**
     * Verifica se todos os testes de uma funcionalidade estão habilitados
     */
    public boolean areAllTestsEnabledFor(String funcionalidade) {
        return menuConfig.areAllTestsEnabledFor(funcionalidade);
    }

    // ========================================
    // MÉTODOS UTILITÁRIOS
    // ========================================

    /**
     * Retorna o número total de funcionalidades habilitadas no menu
     */
    public int getTotalEnabledFeatures() {
        return menuConfig.countEnabledFeatures();
    }

    /**
     * Verifica se pelo menos uma funcionalidade está habilitada
     */
    public boolean hasAnyFeatureEnabled() {
        return menuConfig.hasAnyMenuEnabled();
    }

    /**
     * Gera um resumo das funcionalidades habilitadas
     */
    public String generateFeatureSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("=== RESUMO DO MENU DE FUNCIONALIDADES ===\n\n");
        
        summary.append("📋 FUNCIONALIDADES PRINCIPAIS:\n");
        if (shouldShowDetalhesViagem()) {
            summary.append("✅ Detalhes da Viagem\n");
        }
        if (shouldShowRotaEMapa()) {
            summary.append("✅ Rota e Mapa\n");
        }
        if (shouldShowChecklist()) {
            summary.append("✅ Checklist\n");
        }
        if (shouldShowDiarioBordo()) {
            summary.append("✅ Diário de Bordo\n");
        }
        if (shouldShowCustos()) {
            summary.append("✅ Custos\n");
        }
        
        summary.append("\n📊 FUNCIONALIDADES EXTRAS:\n");
        if (shouldShowFuncionalidadesExtras()) {
            summary.append("✅ Dashboard e Estatísticas\n");
        }
        
        summary.append("\n📈 TOTAL: ").append(getTotalEnabledFeatures()).append(" funcionalidades habilitadas");
        
        return summary.toString();
    }

    /**
     * Verifica se uma funcionalidade específica está completamente habilitada
     * (tanto a funcionalidade principal quanto suas sub-funcionalidades)
     */
    public boolean isFeatureCompletelyEnabled(String funcionalidade) {
        switch (funcionalidade.toLowerCase()) {
            case "detalhes":
                return shouldShowDetalhesViagem() && 
                       shouldShowInformacoesBasicas() && 
                       shouldShowDadosVeiculo() && 
                       shouldShowEstimativasCusto();
            case "rota":
                return shouldShowRotaEMapa() && 
                       shouldShowCalculoRota() && 
                       shouldShowOtimizacaoRota() && 
                       shouldShowMapasExternos();
            case "checklist":
                return shouldShowChecklist() && 
                       shouldShowTarefasPreparacao() && 
                       shouldShowDocumentosNecessarios() && 
                       shouldShowEquipamentos();
            case "diario":
                return shouldShowDiarioBordo() && 
                       shouldShowRegistrosViagem() && 
                       shouldShowCondicaoEstrada() && 
                       shouldShowCondicaoClima();
            case "custos":
                return shouldShowCustos() && 
                       shouldShowAbastecimentos() && 
                       shouldShowControleGastos() && 
                       shouldShowRelatorioFinanceiro();
            default:
                return false;
        }
    }

    /**
     * Obtém a configuração do menu
     */
    public MenuDeFuncionalidades getMenuConfig() {
        return menuConfig;
    }
}