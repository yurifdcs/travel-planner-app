package com.travel.features.dashboard;

import com.travel.features.BaseFeatureTest;
import com.travel.entity.Viagem;
import com.travel.repository.ViagemRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para as funcionalidades do Dashboard
 * Controlados pela feature flag
 */
public class DashboardFeatureTest extends BaseFeatureTest {

    @Autowired
    private ViagemRepository viagemRepository;

    @Test
    @Transactional
    public void testEstatisticasViagens() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isDashboardEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Dashboard desabilitada");
            return;
        }

        // Given
        Viagem viagem1 = new Viagem();
        viagem1.setOrigem("São Paulo");
        viagem1.setDestino("Rio de Janeiro");
        viagem1.setDistanciaKm(430.0);
        viagem1.setDataCriacao(LocalDateTime.now());

        Viagem viagem2 = new Viagem();
        viagem2.setOrigem("Brasília");
        viagem2.setDestino("Salvador");
        viagem2.setDistanciaKm(1200.0);
        viagem2.setDataCriacao(LocalDateTime.now());

        viagemRepository.save(viagem1);
        viagemRepository.save(viagem2);

        // When
        var todasViagens = viagemRepository.findAll();

        // Then
        assertTrue(todasViagens.size() >= 2);
        
        // Calcular estatísticas
        double totalDistancia = todasViagens.stream()
            .mapToDouble(v -> v.getDistanciaKm() != null ? v.getDistanciaKm() : 0.0)
            .sum();
        
        assertTrue(totalDistancia >= 1630.0); // 430 + 1200
        
        System.out.println("✅ Teste de estatísticas do dashboard passou!");
    }

    @Test
    @Transactional
    public void testContarViagens() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isDashboardEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Dashboard desabilitada");
            return;
        }

        // Given
        Viagem viagem1 = new Viagem();
        viagem1.setOrigem("São Paulo");
        viagem1.setDestino("Rio de Janeiro");
        viagem1.setDataCriacao(LocalDateTime.now());

        Viagem viagem2 = new Viagem();
        viagem2.setOrigem("Brasília");
        viagem2.setDestino("Salvador");
        viagem2.setDataCriacao(LocalDateTime.now());

        viagemRepository.save(viagem1);
        viagemRepository.save(viagem2);

        // When
        long totalViagens = viagemRepository.count();

        // Then
        assertTrue(totalViagens >= 2);
        
        System.out.println("✅ Teste de contagem de viagens passou!");
    }

    @Test
    @Transactional
    public void testViagensPorPeriodo() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isDashboardEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Dashboard desabilitada");
            return;
        }

        // Given
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime ontem = agora.minusDays(1);

        Viagem viagemRecente = new Viagem();
        viagemRecente.setOrigem("São Paulo");
        viagemRecente.setDestino("Rio de Janeiro");
        viagemRecente.setDataCriacao(agora);

        Viagem viagemAntiga = new Viagem();
        viagemAntiga.setOrigem("Brasília");
        viagemAntiga.setDestino("Salvador");
        viagemAntiga.setDataCriacao(ontem);

        viagemRepository.save(viagemRecente);
        viagemRepository.save(viagemAntiga);

        // When
        var todasViagens = viagemRepository.findAll();

        // Then
        var viagensRecentes = todasViagens.stream()
            .filter(v -> v.getDataCriacao() != null && 
                        v.getDataCriacao().isAfter(ontem.plusHours(12)))
            .count();

        assertTrue(viagensRecentes >= 1);
        
        System.out.println("✅ Teste de viagens por período passou!");
    }
}