package com.travel.features.parada;

import com.travel.features.BaseFeatureTest;
import com.travel.entity.Parada;
import com.travel.entity.Viagem;
import com.travel.repository.ParadaRepository;
import com.travel.repository.ViagemRepository;
import com.travel.service.ParadaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para as funcionalidades de Parada
 * Controlados pela feature flag
 */
public class ParadaFeatureTest extends BaseFeatureTest {

    @Autowired
    private ParadaService paradaService;

    @Autowired
    private ParadaRepository paradaRepository;

    @Autowired
    private ViagemRepository viagemRepository;

    @Test
    @Transactional
    public void testCriarParada() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isParadaEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Parada desabilitada");
            return;
        }

        // Given
        Viagem viagem = new Viagem();
        viagem.setOrigem("São Paulo");
        viagem.setDestino("Rio de Janeiro");
        viagem.setDataCriacao(LocalDateTime.now());
        Viagem viagemSalva = viagemRepository.save(viagem);

        Parada parada = new Parada();
        parada.setNome("Posto Shell");
        parada.setTipo(Parada.TipoParada.POSTO_COMBUSTIVEL);
        parada.setViagem(viagemSalva);
        parada.setOrdemParada(1);

        // When
        Parada paradaSalva = paradaRepository.save(parada);

        // Then
        assertNotNull(paradaSalva.getId());
        assertEquals("Posto Shell", paradaSalva.getNome());
        assertEquals(Parada.TipoParada.POSTO_COMBUSTIVEL, paradaSalva.getTipo());
        assertEquals(1, paradaSalva.getOrdemParada());
        
        System.out.println("✅ Teste de criação de parada passou!");
    }

    @Test
    @Transactional
    public void testListarParadasPorViagem() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isParadaEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Parada desabilitada");
            return;
        }

        // Given
        Viagem viagem = new Viagem();
        viagem.setOrigem("São Paulo");
        viagem.setDestino("Rio de Janeiro");
        viagem.setDataCriacao(LocalDateTime.now());
        Viagem viagemSalva = viagemRepository.save(viagem);

        Parada parada1 = new Parada();
        parada1.setNome("Posto 1");
        parada1.setTipo(Parada.TipoParada.POSTO_COMBUSTIVEL);
        parada1.setViagem(viagemSalva);
        parada1.setOrdemParada(1);

        Parada parada2 = new Parada();
        parada2.setNome("Restaurante");
        parada2.setTipo(Parada.TipoParada.RESTAURANTE);
        parada2.setViagem(viagemSalva);
        parada2.setOrdemParada(2);

        paradaRepository.save(parada1);
        paradaRepository.save(parada2);

        // When
        var paradas = paradaRepository.findByViagemIdOrderByOrdemParada(viagemSalva.getId());

        // Then
        assertEquals(2, paradas.size());
        
        System.out.println("✅ Teste de listagem de paradas passou!");
    }

    @Test
    @Transactional
    public void testAtualizarParada() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isParadaEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Parada desabilitada");
            return;
        }

        // Given
        Viagem viagem = new Viagem();
        viagem.setOrigem("São Paulo");
        viagem.setDestino("Rio de Janeiro");
        viagem.setDataCriacao(LocalDateTime.now());
        Viagem viagemSalva = viagemRepository.save(viagem);

        Parada parada = new Parada();
        parada.setNome("Posto");
        parada.setTipo(Parada.TipoParada.POSTO_COMBUSTIVEL);
        parada.setViagem(viagemSalva);
        Parada paradaSalva = paradaRepository.save(parada);

        // When
        paradaSalva.setNome("Posto Shell");
        Parada paradaAtualizada = paradaRepository.save(paradaSalva);

        // Then
        assertEquals("Posto Shell", paradaAtualizada.getNome());
        
        System.out.println("✅ Teste de atualização de parada passou!");
    }

    @Test
    @Transactional
    public void testDeletarParada() {
        // Verifica se a feature está habilitada
        if (!featureFlagService.isParadaEnabled()) {
            System.out.println("⚠️ Teste pulado: Feature de Parada desabilitada");
            return;
        }

        // Given
        Viagem viagem = new Viagem();
        viagem.setOrigem("São Paulo");
        viagem.setDestino("Rio de Janeiro");
        viagem.setDataCriacao(LocalDateTime.now());
        Viagem viagemSalva = viagemRepository.save(viagem);

        Parada parada = new Parada();
        parada.setNome("Posto");
        parada.setTipo(Parada.TipoParada.POSTO_COMBUSTIVEL);
        parada.setViagem(viagemSalva);
        Parada paradaSalva = paradaRepository.save(parada);

        // When
        paradaRepository.deleteById(paradaSalva.getId());

        // Then
        assertFalse(paradaRepository.findById(paradaSalva.getId()).isPresent());
        
        System.out.println("✅ Teste de exclusão de parada passou!");
    }
}