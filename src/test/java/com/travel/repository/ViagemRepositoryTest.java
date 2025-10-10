package com.travel.repository;

import com.travel.entity.Viagem;
import com.travel.entity.Viagem.StatusViagem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("ViagemRepository Integration Tests")
class ViagemRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ViagemRepository viagemRepository;

    private Viagem viagemSalva1;
    private Viagem viagemSalva2;
    private Viagem viagemSalva3;

    @BeforeEach
    void setUp() {
        // Limpar dados existentes
        viagemRepository.deleteAll();
        entityManager.flush();
        entityManager.clear();

        // Criar viagens de teste
        viagemSalva1 = new Viagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        viagemSalva1.setDistanciaKm(434.0);
        viagemSalva1.setCustoEstimado(213.5);
        viagemSalva1.setStatus(StatusViagem.PLANEJAMENTO);
        viagemSalva1 = entityManager.persistAndFlush(viagemSalva1);

        viagemSalva2 = new Viagem("Belo Horizonte/MG", "Salvador/BA", 10.5, 6.10);
        viagemSalva2.setDistanciaKm(1200.0);
        viagemSalva2.setCustoEstimado(696.4);
        viagemSalva2.setStatus(StatusViagem.EM_ANDAMENTO);
        viagemSalva2 = entityManager.persistAndFlush(viagemSalva2);

        viagemSalva3 = new Viagem("Porto Alegre/RS", "Florianópolis/SC", 13.2, 5.75);
        viagemSalva3.setDistanciaKm(476.0);
        viagemSalva3.setCustoEstimado(207.3);
        viagemSalva3.setStatus(StatusViagem.CONCLUIDA);
        viagemSalva3 = entityManager.persistAndFlush(viagemSalva3);

        entityManager.clear();
    }

    @Test
    @DisplayName("Deve salvar e buscar viagem por ID")
    void shouldSaveAndFindViagemById() {
        Optional<Viagem> viagemEncontrada = viagemRepository.findById(viagemSalva1.getId());

        assertTrue(viagemEncontrada.isPresent());
        assertEquals("São Paulo/SP", viagemEncontrada.get().getOrigem());
        assertEquals("Rio de Janeiro/RJ", viagemEncontrada.get().getDestino());
        assertEquals(12.0, viagemEncontrada.get().getConsumoMedio());
    }

    @Test
    @DisplayName("Deve buscar viagens por status")
    void shouldFindViagensByStatus() {
        List<Viagem> viagensPlanejamento = viagemRepository.findByStatus(StatusViagem.PLANEJAMENTO);
        List<Viagem> viagensAndamento = viagemRepository.findByStatus(StatusViagem.EM_ANDAMENTO);
        List<Viagem> viagensConcluidas = viagemRepository.findByStatus(StatusViagem.CONCLUIDA);

        assertEquals(1, viagensPlanejamento.size());
        assertEquals(1, viagensAndamento.size());
        assertEquals(1, viagensConcluidas.size());

        assertEquals("São Paulo/SP", viagensPlanejamento.get(0).getOrigem());
        assertEquals("Belo Horizonte/MG", viagensAndamento.get(0).getOrigem());
        assertEquals("Porto Alegre/RS", viagensConcluidas.get(0).getOrigem());
    }

    @Test
    @DisplayName("Deve buscar viagens por origem (ignorando maiúsculas)")
    void shouldFindViagensByOrigemIgnoreCase() {
        List<Viagem> viagens1 = viagemRepository.findByOrigemIgnoreCaseContaining("são paulo");
        List<Viagem> viagens2 = viagemRepository.findByOrigemIgnoreCaseContaining("SÃO PAULO");
        List<Viagem> viagens3 = viagemRepository.findByOrigemIgnoreCaseContaining("paulo");

        assertEquals(1, viagens1.size());
        assertEquals(1, viagens2.size());
        assertEquals(1, viagens3.size());
        
        assertEquals("São Paulo/SP", viagens1.get(0).getOrigem());
    }

    @Test
    @DisplayName("Deve buscar viagens por destino (ignorando maiúsculas)")
    void shouldFindViagensByDestinoIgnoreCase() {
        List<Viagem> viagens1 = viagemRepository.findByDestinoIgnoreCaseContaining("rio");
        List<Viagem> viagens2 = viagemRepository.findByDestinoIgnoreCaseContaining("RIO DE JANEIRO");
        List<Viagem> viagens3 = viagemRepository.findByDestinoIgnoreCaseContaining("salvador");

        assertEquals(1, viagens1.size());
        assertEquals(1, viagens2.size());
        assertEquals(1, viagens3.size());
    }

    @Test
    @DisplayName("Deve buscar viagens por origem e destino")
    void shouldFindViagensByOrigemAndDestino() {
        List<Viagem> viagens = viagemRepository.findByOrigemAndDestino("São Paulo", "Rio");

        assertEquals(1, viagens.size());
        assertEquals("São Paulo/SP", viagens.get(0).getOrigem());
        assertEquals("Rio de Janeiro/RJ", viagens.get(0).getDestino());
    }

    @Test
    @DisplayName("Deve buscar viagens por período de criação")
    void shouldFindViagensByDataCriacaoBetween() {
        LocalDateTime inicio = LocalDateTime.now().minusDays(1);
        LocalDateTime fim = LocalDateTime.now().plusDays(1);

        List<Viagem> viagens = viagemRepository.findByDataCriacaoBetween(inicio, fim);

        assertEquals(3, viagens.size());
    }

    @Test
    @DisplayName("Deve buscar viagens por status ordenadas por data de criação")
    void shouldFindByStatusOrderByDataCriacaoDesc() {
        // Adicionar mais uma viagem de planejamento para testar ordenação
        Viagem novaViagem = new Viagem("Brasília/DF", "Goiânia/GO", 11.0, 5.80);
        novaViagem.setStatus(StatusViagem.PLANEJAMENTO);
        entityManager.persistAndFlush(novaViagem);

        List<Viagem> viagens = viagemRepository.findByStatusOrderByDataCriacaoDesc(StatusViagem.PLANEJAMENTO);

        assertEquals(2, viagens.size());
        // Deve estar ordenado por data de criação decrescente
        assertTrue(viagens.get(0).getDataCriacao().isAfter(viagens.get(1).getDataCriacao()) ||
                  viagens.get(0).getDataCriacao().isEqual(viagens.get(1).getDataCriacao()));
    }

    @Test
    @DisplayName("Deve contar viagens por status")
    void shouldCountViagensByStatus() {
        long planejamento = viagemRepository.countByStatus(StatusViagem.PLANEJAMENTO);
        long andamento = viagemRepository.countByStatus(StatusViagem.EM_ANDAMENTO);
        long concluidas = viagemRepository.countByStatus(StatusViagem.CONCLUIDA);
        long canceladas = viagemRepository.countByStatus(StatusViagem.CANCELADA);

        assertEquals(1, planejamento);
        assertEquals(1, andamento);
        assertEquals(1, concluidas);
        assertEquals(0, canceladas);
    }

    @Test
    @DisplayName("Deve somar custo de viagens completas")
    void shouldSomarCustoViagensCompletas() {
        Double custoTotal = viagemRepository.somarCustoViagensCompletas();

        assertNotNull(custoTotal);
        assertEquals(207.3, custoTotal, 0.01);
    }

    @Test
    @DisplayName("Deve calcular média de distância das viagens")
    void shouldCalculateMediaDistanciaViagens() {
        Double mediaDistancia = viagemRepository.mediaDistanciaViagens();

        assertNotNull(mediaDistancia);
        // (434 + 1200 + 476) / 3 = 703.33...
        assertEquals(703.33, mediaDistancia, 0.1);
    }

    @Test
    @DisplayName("Deve deletar viagem")
    void shouldDeleteViagem() {
        Long id = viagemSalva1.getId();
        
        viagemRepository.deleteById(id);
        
        Optional<Viagem> viagemDeletada = viagemRepository.findById(id);
        assertFalse(viagemDeletada.isPresent());
    }

    @Test
    @DisplayName("Deve listar todas as viagens")
    void shouldFindAllViagens() {
        List<Viagem> todasViagens = viagemRepository.findAll();

        assertEquals(3, todasViagens.size());
    }

    @Test
    @DisplayName("Deve atualizar viagem existente")
    void shouldUpdateExistingViagem() {
        Viagem viagem = viagemRepository.findById(viagemSalva1.getId()).orElseThrow();
        
        viagem.setStatus(StatusViagem.EM_ANDAMENTO);
        viagem.setDataInicio(LocalDateTime.now());
        
        Viagem viagemAtualizada = viagemRepository.save(viagem);
        
        assertEquals(StatusViagem.EM_ANDAMENTO, viagemAtualizada.getStatus());
        assertNotNull(viagemAtualizada.getDataInicio());
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não encontrar viagens")
    void shouldReturnEmptyListWhenNotFound() {
        List<Viagem> viagens = viagemRepository.findByOrigemIgnoreCaseContaining("Cidade Inexistente");

        assertTrue(viagens.isEmpty());
    }

    @Test
    @DisplayName("Deve retornar null quando somar custos sem viagens completas")
    void shouldReturnNullWhenSumCostWithoutCompletedTrips() {
        // Alterar status da única viagem concluída
        viagemSalva3.setStatus(StatusViagem.PLANEJAMENTO);
        viagemRepository.save(viagemSalva3);

        Double custoTotal = viagemRepository.somarCustoViagensCompletas();

        assertNull(custoTotal);
    }

    @Test
    @DisplayName("Deve buscar viagens com parâmetros parciais")
    void shouldFindViagensByPartialParameters() {
        List<Viagem> viagensSP = viagemRepository.findByOrigemIgnoreCaseContaining("SP");
        List<Viagem> viagensBA = viagemRepository.findByDestinoIgnoreCaseContaining("BA");

        assertEquals(1, viagensSP.size());
        assertEquals(1, viagensBA.size());
        
        assertTrue(viagensSP.get(0).getOrigem().contains("SP"));
        assertTrue(viagensBA.get(0).getDestino().contains("BA"));
    }
}