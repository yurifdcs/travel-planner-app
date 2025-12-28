package com.travel.features.viagem;

import com.travel.features.BaseFeatureTest;
import com.travel.entity.Viagem;
import com.travel.repository.ViagemRepository;
import com.travel.service.ViagemService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para as funcionalidades de Viagem
 * Controlados pela feature flag
 */
public class ViagemFeatureTest extends BaseFeatureTest {

    @Autowired
    private ViagemService viagemService;

    @Autowired
    private ViagemRepository viagemRepository;

    @Test
    @Transactional
    public void testCriarViagem() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isViagemEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Viagem desabilitada");
            return;
        }

        // Given
        Viagem viagem = new Viagem();
        viagem.setOrigem("São Paulo");
        viagem.setDestino("Rio de Janeiro");
        viagem.setDistanciaKm(430.0);
        viagem.setConsumoMedio(12.0);
        viagem.setPrecoCombustivel(5.50);
        viagem.setDataCriacao(LocalDateTime.now());

        // When
        Viagem viagemSalva = viagemRepository.save(viagem);

        // Then
        assertNotNull(viagemSalva.getId());
        assertEquals("São Paulo", viagemSalva.getOrigem());
        assertEquals("Rio de Janeiro", viagemSalva.getDestino());
        assertEquals(430.0, viagemSalva.getDistanciaKm());
        
        System.out.println("✅ Teste de criação de viagem passou!");
    }

    @Test
    @Transactional
    public void testListarViagens() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isViagemEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Viagem desabilitada");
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
        var viagens = viagemRepository.findAll();

        // Then
        assertTrue(viagens.size() >= 2);
        
        System.out.println("✅ Teste de listagem de viagens passou!");
    }

    @Test
    @Transactional
    public void testAtualizarViagem() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isViagemEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Viagem desabilitada");
            return;
        }

        // Given
        Viagem viagem = new Viagem();
        viagem.setOrigem("São Paulo");
        viagem.setDestino("Rio de Janeiro");
        viagem.setDataCriacao(LocalDateTime.now());
        Viagem viagemSalva = viagemRepository.save(viagem);

        // When
        viagemSalva.setDestino("Belo Horizonte");
        Viagem viagemAtualizada = viagemRepository.save(viagemSalva);

        // Then
        assertEquals("Belo Horizonte", viagemAtualizada.getDestino());
        
        System.out.println("✅ Teste de atualização de viagem passou!");
    }

    @Test
    @Transactional
    public void testDeletarViagem() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isViagemEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Viagem desabilitada");
            return;
        }

        // Given
        Viagem viagem = new Viagem();
        viagem.setOrigem("São Paulo");
        viagem.setDestino("Rio de Janeiro");
        viagem.setDataCriacao(LocalDateTime.now());
        Viagem viagemSalva = viagemRepository.save(viagem);

        // When
        viagemRepository.deleteById(viagemSalva.getId());

        // Then
        assertFalse(viagemRepository.findById(viagemSalva.getId()).isPresent());
        
        System.out.println("✅ Teste de exclusão de viagem passou!");
    }
}