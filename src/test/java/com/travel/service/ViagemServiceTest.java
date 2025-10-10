package com.travel.service;

import com.travel.entity.Viagem;
import com.travel.entity.Viagem.StatusViagem;
import com.travel.repository.ViagemRepository;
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
@DisplayName("ViagemService Unit Tests")
class ViagemServiceTest {

    @Mock
    private ViagemRepository viagemRepository;

    @Mock
    private RotaService rotaService;

    @InjectMocks
    private ViagemService viagemService;

    private Viagem viagemTeste;

    @BeforeEach
    void setUp() {
        viagemTeste = new Viagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        viagemTeste.setId(1L);
        viagemTeste.setDistanciaKm(434.0);
        viagemTeste.setCustoEstimado(213.5);
    }

    @Test
    @DisplayName("Deve listar todas as viagens")
    void shouldListAllViagens() {
        // Given
        List<Viagem> viagensEsperadas = Arrays.asList(viagemTeste);
        when(viagemRepository.findAll()).thenReturn(viagensEsperadas);

        // When
        List<Viagem> viagens = viagemService.listarTodas();

        // Then
        assertEquals(1, viagens.size());
        assertEquals(viagemTeste, viagens.get(0));
        verify(viagemRepository).findAll();
    }

    @Test
    @DisplayName("Deve listar viagens por status")
    void shouldListViagensByStatus() {
        // Given
        List<Viagem> viagensEsperadas = Arrays.asList(viagemTeste);
        when(viagemRepository.findByStatus(StatusViagem.PLANEJAMENTO)).thenReturn(viagensEsperadas);

        // When
        List<Viagem> viagens = viagemService.listarPorStatus(StatusViagem.PLANEJAMENTO);

        // Then
        assertEquals(1, viagens.size());
        assertEquals(viagemTeste, viagens.get(0));
        verify(viagemRepository).findByStatus(StatusViagem.PLANEJAMENTO);
    }

    @Test
    @DisplayName("Deve buscar viagem por ID")
    void shouldFindViagemById() {
        // Given
        when(viagemRepository.findById(1L)).thenReturn(Optional.of(viagemTeste));

        // When
        Optional<Viagem> viagem = viagemService.buscarPorId(1L);

        // Then
        assertTrue(viagem.isPresent());
        assertEquals(viagemTeste, viagem.get());
        verify(viagemRepository).findById(1L);
    }

    @Test
    @DisplayName("Deve retornar Optional vazio quando viagem não existe")
    void shouldReturnEmptyOptionalWhenViagemNotExists() {
        // Given
        when(viagemRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        Optional<Viagem> viagem = viagemService.buscarPorId(999L);

        // Then
        assertFalse(viagem.isPresent());
        verify(viagemRepository).findById(999L);
    }

    @Test
    @DisplayName("Deve salvar nova viagem")
    void shouldSaveNewViagem() {
        // Given
        Viagem novaViagem = new Viagem("Brasília/DF", "Goiânia/GO", 11.0, 5.80);
        when(viagemRepository.save(any(Viagem.class))).thenReturn(novaViagem);

        // When
        Viagem viagemSalva = viagemService.salvar(novaViagem);

        // Then
        assertNotNull(viagemSalva);
        assertNotNull(viagemSalva.getDataCriacao());
        assertEquals(StatusViagem.PLANEJAMENTO, viagemSalva.getStatus());
        verify(viagemRepository).save(novaViagem);
    }

    @Test
    @DisplayName("Deve atualizar viagem existente")
    void shouldUpdateExistingViagem() {
        // Given
        viagemTeste.setId(1L);
        when(viagemRepository.save(viagemTeste)).thenReturn(viagemTeste);

        // When
        Viagem viagemSalva = viagemService.salvar(viagemTeste);

        // Then
        assertNotNull(viagemSalva);
        assertEquals(1L, viagemSalva.getId());
        verify(viagemRepository).save(viagemTeste);
    }

    @Test
    @DisplayName("Deve criar viagem com cálculo de rota")
    void shouldCreateViagemWithRouteCalculation() {
        // Given
        String origem = "São Paulo/SP";
        String destino = "Rio de Janeiro/RJ";
        Double consumoMedio = 12.0;
        Double precoCombustivel = 5.90;

        when(rotaService.calcularDistancia(origem, destino)).thenReturn(434.0);
        when(rotaService.calcularTempoViagem(origem, destino)).thenReturn(5.4);
        when(viagemRepository.save(any(Viagem.class))).thenAnswer(invocation -> {
            Viagem viagem = invocation.getArgument(0);
            viagem.setId(1L);
            return viagem;
        });

        // When
        Viagem viagemCriada = viagemService.criarViagem(origem, destino, consumoMedio, precoCombustivel);

        // Then
        assertNotNull(viagemCriada);
        assertEquals(origem, viagemCriada.getOrigem());
        assertEquals(destino, viagemCriada.getDestino());
        assertEquals(434.0, viagemCriada.getDistanciaKm());
        assertEquals(5.4, viagemCriada.getTempoEstimadoHoras());
        assertNotNull(viagemCriada.getCustoEstimado());
        
        verify(rotaService).calcularDistancia(origem, destino);
        verify(rotaService).calcularTempoViagem(origem, destino);
        verify(viagemRepository).save(any(Viagem.class));
    }

    @Test
    @DisplayName("Deve criar viagem mesmo com erro no cálculo de rota")
    void shouldCreateViagemEvenWithRouteCalculationError() {
        // Given
        String origem = "São Paulo/SP";
        String destino = "Rio de Janeiro/RJ";
        Double consumoMedio = 12.0;
        Double precoCombustivel = 5.90;

        when(rotaService.calcularDistancia(origem, destino)).thenThrow(new RuntimeException("Erro API"));
        when(viagemRepository.save(any(Viagem.class))).thenAnswer(invocation -> {
            Viagem viagem = invocation.getArgument(0);
            viagem.setId(1L);
            return viagem;
        });

        // When
        Viagem viagemCriada = viagemService.criarViagem(origem, destino, consumoMedio, precoCombustivel);

        // Then
        assertNotNull(viagemCriada);
        assertEquals(origem, viagemCriada.getOrigem());
        assertEquals(destino, viagemCriada.getDestino());
        assertNull(viagemCriada.getDistanciaKm()); // Não calculou devido ao erro
        
        verify(rotaService).calcularDistancia(origem, destino);
        verify(viagemRepository).save(any(Viagem.class));
    }

    @Test
    @DisplayName("Deve iniciar viagem")
    void shouldStartViagem() {
        // Given
        when(viagemRepository.findById(1L)).thenReturn(Optional.of(viagemTeste));
        when(viagemRepository.save(any(Viagem.class))).thenReturn(viagemTeste);

        // When
        Viagem viagemIniciada = viagemService.iniciarViagem(1L);

        // Then
        assertEquals(StatusViagem.EM_ANDAMENTO, viagemIniciada.getStatus());
        assertNotNull(viagemIniciada.getDataInicio());
        
        verify(viagemRepository).findById(1L);
        verify(viagemRepository).save(viagemTeste);
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar iniciar viagem inexistente")
    void shouldThrowExceptionWhenStartingNonExistentViagem() {
        // Given
        when(viagemRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            viagemService.iniciarViagem(999L);
        });

        assertEquals("Viagem não encontrada", exception.getMessage());
        verify(viagemRepository).findById(999L);
        verify(viagemRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve finalizar viagem")
    void shouldFinishViagem() {
        // Given
        when(viagemRepository.findById(1L)).thenReturn(Optional.of(viagemTeste));
        when(viagemRepository.save(any(Viagem.class))).thenReturn(viagemTeste);

        // When
        Viagem viagemFinalizada = viagemService.finalizarViagem(1L);

        // Then
        assertEquals(StatusViagem.CONCLUIDA, viagemFinalizada.getStatus());
        assertNotNull(viagemFinalizada.getDataFim());
        
        verify(viagemRepository).findById(1L);
        verify(viagemRepository).save(viagemTeste);
    }

    @Test
    @DisplayName("Deve excluir viagem")
    void shouldDeleteViagem() {
        // When
        viagemService.excluir(1L);

        // Then
        verify(viagemRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Deve buscar viagens por origem e destino")
    void shouldFindViagensByOrigemAndDestino() {
        // Given
        List<Viagem> viagensEsperadas = Arrays.asList(viagemTeste);
        when(viagemRepository.findByOrigemAndDestino("São Paulo", "Rio")).thenReturn(viagensEsperadas);

        // When
        List<Viagem> viagens = viagemService.buscarPorOrigemEDestino("São Paulo", "Rio");

        // Then
        assertEquals(1, viagens.size());
        assertEquals(viagemTeste, viagens.get(0));
        verify(viagemRepository).findByOrigemAndDestino("São Paulo", "Rio");
    }

    @Test
    @DisplayName("Deve buscar viagens por período")
    void shouldFindViagensByPeriod() {
        // Given
        LocalDateTime inicio = LocalDateTime.of(2024, 1, 1, 0, 0);
        LocalDateTime fim = LocalDateTime.of(2024, 1, 31, 23, 59);
        List<Viagem> viagensEsperadas = Arrays.asList(viagemTeste);
        when(viagemRepository.findByDataCriacaoBetween(inicio, fim)).thenReturn(viagensEsperadas);

        // When
        List<Viagem> viagens = viagemService.buscarPorPeriodo(inicio, fim);

        // Then
        assertEquals(1, viagens.size());
        verify(viagemRepository).findByDataCriacaoBetween(inicio, fim);
    }

    @Test
    @DisplayName("Deve contar viagens por status")
    void shouldCountViagensByStatus() {
        // Given
        when(viagemRepository.countByStatus(StatusViagem.PLANEJAMENTO)).thenReturn(5L);

        // When
        long count = viagemService.contarPorStatus(StatusViagem.PLANEJAMENTO);

        // Then
        assertEquals(5L, count);
        verify(viagemRepository).countByStatus(StatusViagem.PLANEJAMENTO);
    }

    @Test
    @DisplayName("Deve calcular custo total de viagens completas")
    void shouldCalculateTotalCostOfCompletedTrips() {
        // Given
        when(viagemRepository.somarCustoViagensCompletas()).thenReturn(1500.75);

        // When
        Double custoTotal = viagemService.calcularCustoTotalViagensCompletas();

        // Then
        assertEquals(1500.75, custoTotal);
        verify(viagemRepository).somarCustoViagensCompletas();
    }

    @Test
    @DisplayName("Deve calcular média de distância das viagens")
    void shouldCalculateAverageDistanceOfTrips() {
        // Given
        when(viagemRepository.mediaDistanciaViagens()).thenReturn(850.5);

        // When
        Double mediaDistancia = viagemService.calcularMediaDistanciaViagens();

        // Then
        assertEquals(850.5, mediaDistancia);
        verify(viagemRepository).mediaDistanciaViagens();
    }

    @Test
    @DisplayName("Deve atualizar custo estimado")
    void shouldUpdateEstimatedCost() {
        // Given
        when(viagemRepository.findById(1L)).thenReturn(Optional.of(viagemTeste));
        when(viagemRepository.save(any(Viagem.class))).thenReturn(viagemTeste);

        // When
        Viagem viagemAtualizada = viagemService.atualizarCustoEstimado(1L, 6.50);

        // Then
        assertEquals(6.50, viagemAtualizada.getPrecoCombustivel());
        assertNotNull(viagemAtualizada.getCustoEstimado());
        
        verify(viagemRepository).findById(1L);
        verify(viagemRepository).save(viagemTeste);
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar custo de viagem inexistente")
    void shouldThrowExceptionWhenUpdatingCostOfNonExistentTrip() {
        // Given
        when(viagemRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            viagemService.atualizarCustoEstimado(999L, 6.50);
        });

        assertEquals("Viagem não encontrada", exception.getMessage());
        verify(viagemRepository).findById(999L);
        verify(viagemRepository, never()).save(any());
    }
}