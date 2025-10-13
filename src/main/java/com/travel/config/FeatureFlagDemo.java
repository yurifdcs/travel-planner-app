package com.travel.config;

import com.travel.service.FeatureFlagService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Demonstração do sistema de Feature Flags na inicialização
 */
@Component
public class FeatureFlagDemo implements CommandLineRunner {

    @Autowired
    private FeatureFlagService featureFlagService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🎛️  TRAVEL PLANNER - FEATURE FLAGS DEMO");
        System.out.println("=".repeat(60));
        
        // Exibir status das features
        System.out.println(featureFlagService.getFeatureStatus());
        
        System.out.println("=".repeat(60));
        System.out.println("📡 API Endpoints disponíveis:");
        System.out.println("   GET  /api/features           - Listar todas as features");
        System.out.println("   GET  /api/features/status    - Status formatado");
        System.out.println("   GET  /api/features/info      - Informações do sistema");
        System.out.println("   POST /api/features/{nome}/enable  - Habilitar feature");
        System.out.println("   POST /api/features/{nome}/disable - Desabilitar feature");
        System.out.println("=".repeat(60));
        System.out.println("🌐 Aplicação: http://localhost:8080");
        System.out.println("📊 Features API: http://localhost:8080/api/features");
        System.out.println("=".repeat(60) + "\n");
    }
}