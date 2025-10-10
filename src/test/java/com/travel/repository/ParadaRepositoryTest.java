package com.travel.repository;

import com.travel.entity.Parada;
import com.travel.entity.Parada.TipoParada;
import com.travel.entity.Viagem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("ParadaRepository Integration Tests")
class ParadaRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ParadaRepository paradaRepository;

    private Viagem viagem;
    private Parada parada1;
    private Parada parada2;
    private Parada parada3;

    @BeforeEach
    void setUp() {
        // Criar viagem
        viagem = new Viagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        viagem = entityManager.persistAndFlush(viagem);

        // Criar paradas
        parada1 = new Parada("Posto Shell", TipoParada.POSTO_COMBUSTIVEL);
        parada1.setViagem(viagem);
        parada1.setOrdemParada(1);
        parada1 = entityManager.persistAndFlush(parada1);

        parada2 = new Parada("Hotel Fazenda", TipoParada.HOTEL);
        parada2.setViagem(viagem);
        parada2.setOrdemParada(2);
        parada2.setDataChegada(LocalDateTime.now().minusHours(2));
        parada2 = entityManager.persistAndFlush(parada2);

        parada3 = new Parada("Restaurante Mineiro", TipoParada.RESTAURANTE);
        parada3.setViagem(viagem);
        parada3.setOrdemParada(3);
        parada3 = entityManager.persistAndFlush(parada3);

        entityManager.clear();
    }

    @Test
    @DisplayName("Deve buscar paradas por viagem ordenadas por ordem")
    void shouldFindParadasByViagemOrderedByOrdem() {
        List<Parada> paradas = paradaRepository.findByViagemIdOrderByOrdemParada(viagem.getId());

        assertEquals(3, paradas.size());
        assertEquals(1, paradas.get(0).getOrdemParada());
        assertEquals(2, paradas.get(1).getOrdemParada());
        assertEquals(3, paradas.get(2).getOrdemParada());
    }

    @Test
    @DisplayName("Deve buscar paradas por viagem e tipo")
    void shouldFindParadasByViagemAndTipo() {
        List<Parada> postos = paradaRepository.findByViagemIdAndTipo(viagem.getId(), TipoParada.POSTO_COMBUSTIVEL);
        List<Parada> hoteis = paradaRepository.findByViagemIdAndTipo(viagem.getId(), TipoParada.HOTEL);

        assertEquals(1, postos.size());
        assertEquals(1, hoteis.size());
        assertEquals("Posto Shell", postos.get(0).getNome());
        assertEquals("Hotel Fazenda", hoteis.get(0).getNome());
    }

    @Test
    @DisplayName("Deve buscar paradas visitadas")
    void shouldFindParadasVisitadas() {
        List<Parada> visitadas = paradaRepository.findParadasVisitadas(viagem.getId());

        assertEquals(1, visitadas.size());
        assertEquals("Hotel Fazenda", visitadas.get(0).getNome());
        assertNotNull(visitadas.get(0).getDataChegada());
    }

    @Test
    @DisplayName("Deve buscar paradas pendentes")
    void shouldFindParadasPendentes() {
        List<Parada> pendentes = paradaRepository.findParadasPendentes(viagem.getId());

        assertEquals(2, pendentes.size());
        // Deve estar ordenado por ordem
        assertEquals(1, pendentes.get(0).getOrdemParada());
        assertEquals(3, pendentes.get(1).getOrdemParada());
    }

    @Test
    @DisplayName("Deve contar paradas por viagem e tipo")
    void shouldCountParadasByViagemAndTipo() {
        long postos = paradaRepository.countByViagemIdAndTipo(viagem.getId(), TipoParada.POSTO_COMBUSTIVEL);
        long hoteis = paradaRepository.countByViagemIdAndTipo(viagem.getId(), TipoParada.HOTEL);
        long atracoes = paradaRepository.countByViagemIdAndTipo(viagem.getId(), TipoParada.ATRACAO_TURISTICA);

        assertEquals(1, postos);
        assertEquals(1, hoteis);
        assertEquals(0, atracoes);
    }

    @Test
    @DisplayName("Deve buscar paradas por tipo")
    void shouldFindParadasByTipo() {
        List<Parada> restaurantes = paradaRepository.findByTipo(TipoParada.RESTAURANTE);

        assertEquals(1, restaurantes.size());
        assertEquals("Restaurante Mineiro", restaurantes.get(0).getNome());
    }
}