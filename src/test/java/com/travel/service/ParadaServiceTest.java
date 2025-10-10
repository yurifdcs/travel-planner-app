package com.travel.service;

import com.travel.entity.Parada;
import com.travel.entity.Viagem;
import com.travel.entity.Parada.TipoParada;
import com.travel.repository.ParadaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ParadaService Unit Tests")
class ParadaServiceTest {

    @Mock
    private ParadaRepository paradaRepository;

    @Mock
    private ViagemService viagemService;

    @InjectMocks
    private ParadaService paradaService;

    private Viagem viagem;
    private Parada parada;

    @BeforeEach
    void setUp() {
        viagem = new Viagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        viagem.setId(1L);

        parada = new Parada();
        parada.setId(1L);
        parada.setLocal("Posto Shell - Volta Redonda/RJ");
        parada.setTipo(TipoParada.COMBUSTIVEL);
        parada.setViagem(viagem);
        parada.setObservacoes("Parada para abastecer");
        parada.setOrdem(1);
    }

    @Test
    @DisplayName("Deve listar todas as paradas")
    void shouldListAllParadas() {
        // Given
        List<Parada> paradasEsperadas = Arrays.asList(parada);
        when(paradaRepository.findAll()).thenReturn(paradasEsperadas);

        // When
        List<Parada> paradas = paradaService.listarTodas();

        // Then
        assertEquals(1, paradas.size());
        assertEquals(parada, paradas.get(0));
        verify(paradaRepository).findAll();
    }

    @Test
    @DisplayName("Deve buscar parada por ID")
    void shouldFindParadaById() {
        // Given
        when(paradaRepository.findById(1L)).thenReturn(Optional.of(parada));

        // When
        Optional<Parada> resultado = paradaService.buscarPorId(1L);

        // Then
        assertTrue(resultado.isPresent());
        assertEquals(parada, resultado.get());
        verify(paradaRepository).findById(1L);
    }

    @Test
    @DisplayName("Deve retornar Optional vazio quando parada não existe")
    void shouldReturnEmptyOptionalWhenParadaNotExists() {
        // Given
        when(paradaRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        Optional<Parada> resultado = paradaService.buscarPorId(999L);

        // Then
        assertFalse(resultado.isPresent());
        verify(paradaRepository).findById(999L);
    }

    @Test
    @DisplayName("Deve listar paradas por viagem")
    void shouldListParadasByViagem() {
        // Given
        List<Parada> paradasEsperadas = Arrays.asList(parada);
        when(paradaRepository.findByViagemIdOrderByOrdem(1L)).thenReturn(paradasEsperadas);

        // When
        List<Parada> paradas = paradaService.listarPorViagem(1L);

        // Then
        assertEquals(1, paradas.size());
        assertEquals(parada, paradas.get(0));
        verify(paradaRepository).findByViagemIdOrderByOrdem(1L);
    }

    @Test
    @DisplayName("Deve listar paradas por tipo")
    void shouldListParadasByTipo() {
        // Given
        List<Parada> paradasEsperadas = Arrays.asList(parada);
        when(paradaRepository.findByTipo(TipoParada.COMBUSTIVEL)).thenReturn(paradasEsperadas);

        // When
        List<Parada> paradas = paradaService.listarPorTipo(TipoParada.COMBUSTIVEL);

        // Then
        assertEquals(1, paradas.size());
        assertEquals(parada, paradas.get(0));
        verify(paradaRepository).findByTipo(TipoParada.COMBUSTIVEL);
    }

    @Test
    @DisplayName("Deve salvar nova parada")
    void shouldSaveNewParada() {
        // Given
        Parada novaParada = new Parada();
        novaParada.setLocal("Restaurante KM 200");
        novaParada.setTipo(TipoParada.ALIMENTACAO);
        novaParada.setViagem(viagem);

        when(paradaRepository.save(any(Parada.class))).thenReturn(novaParada);

        // When
        Parada paradaSalva = paradaService.salvar(novaParada);

        // Then
        assertNotNull(paradaSalva);
        assertEquals("Restaurante KM 200", paradaSalva.getLocal());
        assertEquals(TipoParada.ALIMENTACAO, paradaSalva.getTipo());
        verify(paradaRepository).save(novaParada);
    }

    @Test
    @DisplayName("Deve criar parada com viagem válida")
    void shouldCreateParadaWithValidViagem() {
        // Given
        when(viagemService.buscarPorId(1L)).thenReturn(Optional.of(viagem));
        when(paradaRepository.countByViagemId(1L)).thenReturn(2L);
        when(paradaRepository.save(any(Parada.class))).thenAnswer(invocation -> {
            Parada p = invocation.getArgument(0);
            p.setId(2L);
            return p;
        });

        // When
        Parada paradaCriada = paradaService.criarParada(1L, "Shopping Center", 
                                                       TipoParada.COMPRAS, "Comprar presentes");

        // Then
        assertNotNull(paradaCriada);
        assertEquals("Shopping Center", paradaCriada.getLocal());
        assertEquals(TipoParada.COMPRAS, paradaCriada.getTipo());
        assertEquals("Comprar presentes", paradaCriada.getObservacoes());
        assertEquals(3, paradaCriada.getOrdem()); // próxima ordem
        assertEquals(viagem, paradaCriada.getViagem());
        
        verify(viagemService).buscarPorId(1L);
        verify(paradaRepository).countByViagemId(1L);
        verify(paradaRepository).save(any(Parada.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar parada com viagem inexistente")
    void shouldThrowExceptionWhenCreatingParadaWithNonExistentViagem() {
        // Given
        when(viagemService.buscarPorId(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            paradaService.criarParada(999L, "Local Teste", TipoParada.DESCANSO, "Observação");
        });

        assertEquals("Viagem não encontrada", exception.getMessage());
        verify(viagemService).buscarPorId(999L);
        verify(paradaRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve excluir parada")
    void shouldDeleteParada() {
        // When
        paradaService.excluir(1L);

        // Then
        verify(paradaRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Deve marcar parada como visitada")
    void shouldMarkParadaAsVisited() {
        // Given
        when(paradaRepository.findById(1L)).thenReturn(Optional.of(parada));
        when(paradaRepository.save(any(Parada.class))).thenReturn(parada);

        // When
        Parada paradaVisitada = paradaService.marcarComoVisitada(1L);

        // Then
        assertTrue(paradaVisitada.isVisitada());
        assertNotNull(paradaVisitada.getDataHoraVisita());
        
        verify(paradaRepository).findById(1L);
        verify(paradaRepository).save(parada);
    }

    @Test
    @DisplayName("Deve lançar exceção ao marcar parada inexistente como visitada")
    void shouldThrowExceptionWhenMarkingNonExistentParadaAsVisited() {
        // Given
        when(paradaRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            paradaService.marcarComoVisitada(999L);
        });

        assertEquals("Parada não encontrada", exception.getMessage());
        verify(paradaRepository).findById(999L);
        verify(paradaRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve atualizar ordem das paradas")
    void shouldUpdateOrdemParadas() {
        // Given
        Parada parada2 = new Parada();
        parada2.setId(2L);
        parada2.setOrdem(2);
        parada2.setViagem(viagem);

        List<Parada> paradas = Arrays.asList(parada, parada2);
        when(paradaRepository.findByViagemIdOrderByOrdem(1L)).thenReturn(paradas);
        when(paradaRepository.saveAll(anyList())).thenReturn(paradas);

        // When
        List<Parada> paradasAtualizadas = paradaService.atualizarOrdem(1L, Arrays.asList(2L, 1L));

        // Then
        assertEquals(2, paradasAtualizadas.size());
        verify(paradaRepository).findByViagemIdOrderByOrdem(1L);
        verify(paradaRepository).saveAll(anyList());
    }

    @Test
    @DisplayName("Deve buscar paradas por região")
    void shouldFindParadasByRegion() {
        // Given
        List<Parada> paradasEsperadas = Arrays.asList(parada);
        when(paradaRepository.findByLocalContainingIgnoreCase("Rio")).thenReturn(paradasEsperadas);

        // When
        List<Parada> paradas = paradaService.buscarPorRegiao("Rio");

        // Then
        assertEquals(1, paradas.size());
        assertEquals(parada, paradas.get(0));
        verify(paradaRepository).findByLocalContainingIgnoreCase("Rio");
    }

    @Test
    @DisplayName("Deve contar paradas por tipo e viagem")
    void shouldCountParadasByTipoAndViagem() {
        // Given
        when(paradaRepository.countByViagemIdAndTipo(1L, TipoParada.COMBUSTIVEL)).thenReturn(3L);

        // When
        long count = paradaService.contarPorTipoEViagem(1L, TipoParada.COMBUSTIVEL);

        // Then
        assertEquals(3L, count);
        verify(paradaRepository).countByViagemIdAndTipo(1L, TipoParada.COMBUSTIVEL);
    }

    @Test
    @DisplayName("Deve listar paradas visitadas")
    void shouldListParadasVisitadas() {
        // Given
        parada.setVisitada(true);
        List<Parada> paradasEsperadas = Arrays.asList(parada);
        when(paradaRepository.findByViagemIdAndVisitadaTrue(1L)).thenReturn(paradasEsperadas);

        // When
        List<Parada> paradasVisitadas = paradaService.listarParadasVisitadas(1L);

        // Then
        assertEquals(1, paradasVisitadas.size());
        assertTrue(paradasVisitadas.get(0).isVisitada());
        verify(paradaRepository).findByViagemIdAndVisitadaTrue(1L);
    }

    @Test
    @DisplayName("Deve listar paradas pendentes")
    void shouldListParadasPendentes() {
        // Given
        List<Parada> paradasEsperadas = Arrays.asList(parada);
        when(paradaRepository.findByViagemIdAndVisitadaFalse(1L)).thenReturn(paradasEsperadas);

        // When
        List<Parada> paradasPendentes = paradaService.listarParadasPendentes(1L);

        // Then
        assertEquals(1, paradasPendentes.size());
        assertFalse(paradasPendentes.get(0).isVisitada());
        verify(paradaRepository).findByViagemIdAndVisitadaFalse(1L);
    }

    @Test
    @DisplayName("Deve buscar próxima parada")
    void shouldFindNextParada() {
        // Given
        when(paradaRepository.findFirstByViagemIdAndVisitadaFalseOrderByOrdem(1L))
                .thenReturn(Optional.of(parada));

        // When
        Optional<Parada> proximaParada = paradaService.buscarProximaParada(1L);

        // Then
        assertTrue(proximaParada.isPresent());
        assertEquals(parada, proximaParada.get());
        verify(paradaRepository).findFirstByViagemIdAndVisitadaFalseOrderByOrdem(1L);
    }

    @Test
    @DisplayName("Deve retornar Optional vazio quando não há próxima parada")
    void shouldReturnEmptyOptionalWhenNoNextParada() {
        // Given
        when(paradaRepository.findFirstByViagemIdAndVisitadaFalseOrderByOrdem(1L))
                .thenReturn(Optional.empty());

        // When
        Optional<Parada> proximaParada = paradaService.buscarProximaParada(1L);

        // Then
        assertFalse(proximaParada.isPresent());
        verify(paradaRepository).findFirstByViagemIdAndVisitadaFalseOrderByOrdem(1L);
    }

    @Test
    @DisplayName("Deve duplicar parada")
    void shouldDuplicateParada() {
        // Given
        when(paradaRepository.findById(1L)).thenReturn(Optional.of(parada));
        when(paradaRepository.countByViagemId(1L)).thenReturn(1L);
        when(paradaRepository.save(any(Parada.class))).thenAnswer(invocation -> {
            Parada p = invocation.getArgument(0);
            p.setId(2L);
            return p;
        });

        // When
        Parada paradaDuplicada = paradaService.duplicarParada(1L);

        // Then
        assertNotNull(paradaDuplicada);
        assertEquals(parada.getLocal(), paradaDuplicada.getLocal());
        assertEquals(parada.getTipo(), paradaDuplicada.getTipo());
        assertEquals(parada.getObservacoes(), paradaDuplicada.getObservacoes());
        assertFalse(paradaDuplicada.isVisitada()); // Nova parada não visitada
        assertEquals(2, paradaDuplicada.getOrdem()); // Nova ordem
        
        verify(paradaRepository).findById(1L);
        verify(paradaRepository).countByViagemId(1L);
        verify(paradaRepository).save(any(Parada.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao duplicar parada inexistente")
    void shouldThrowExceptionWhenDuplicatingNonExistentParada() {
        // Given
        when(paradaRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            paradaService.duplicarParada(999L);
        });

        assertEquals("Parada não encontrada", exception.getMessage());
        verify(paradaRepository).findById(999L);
        verify(paradaRepository, never()).save(any());
    }
}