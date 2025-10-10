package com.travel.service;

import com.travel.entity.DiarioDeBordo;
import com.travel.entity.Viagem;
import com.travel.entity.DiarioDeBordo.TipoGasto;
import com.travel.repository.DiarioDeBordoRepository;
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
@DisplayName("DiarioBordoService Unit Tests")
class DiarioBordoServiceTest {

    @Mock
    private DiarioDeBordoRepository diarioRepository;

    @Mock
    private ViagemService viagemService;

    @InjectMocks
    private DiarioBordoService diarioBordoService;

    private Viagem viagem;
    private DiarioDeBordo entrada;

    @BeforeEach
    void setUp() {
        viagem = new Viagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        viagem.setId(1L);

        entrada = new DiarioDeBordo();
        entrada.setId(1L);
        entrada.setViagem(viagem);
        entrada.setDataHora(LocalDateTime.now());
        entrada.setDescricao("Almoço em Volta Redonda");
        entrada.setLocal("Restaurante Sabor & Arte");
        entrada.setTipoGasto(TipoGasto.ALIMENTACAO);
        entrada.setValorGasto(45.50);
        entrada.setObservacoes("Comida muito boa, atendimento excelente");
    }

    @Test
    @DisplayName("Deve listar todas as entradas")
    void shouldListAllEntradas() {
        // Given
        List<DiarioDeBordo> entradasEsperadas = Arrays.asList(entrada);
        when(diarioRepository.findAll()).thenReturn(entradasEsperadas);

        // When
        List<DiarioDeBordo> entradas = diarioBordoService.listarTodas();

        // Then
        assertEquals(1, entradas.size());
        assertEquals(entrada, entradas.get(0));
        verify(diarioRepository).findAll();
    }

    @Test
    @DisplayName("Deve buscar entrada por ID")
    void shouldFindEntradaById() {
        // Given
        when(diarioRepository.findById(1L)).thenReturn(Optional.of(entrada));

        // When
        Optional<DiarioDeBordo> resultado = diarioBordoService.buscarPorId(1L);

        // Then
        assertTrue(resultado.isPresent());
        assertEquals(entrada, resultado.get());
        verify(diarioRepository).findById(1L);
    }

    @Test
    @DisplayName("Deve retornar Optional vazio quando entrada não existe")
    void shouldReturnEmptyOptionalWhenEntradaNotExists() {
        // Given
        when(diarioRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        Optional<DiarioDeBordo> resultado = diarioBordoService.buscarPorId(999L);

        // Then
        assertFalse(resultado.isPresent());
        verify(diarioRepository).findById(999L);
    }

    @Test
    @DisplayName("Deve listar entradas por viagem")
    void shouldListEntradasByViagem() {
        // Given
        List<DiarioDeBordo> entradasEsperadas = Arrays.asList(entrada);
        when(diarioRepository.findByViagemIdOrderByDataHoraDesc(1L)).thenReturn(entradasEsperadas);

        // When
        List<DiarioDeBordo> entradas = diarioBordoService.listarPorViagem(1L);

        // Then
        assertEquals(1, entradas.size());
        assertEquals(entrada, entradas.get(0));
        verify(diarioRepository).findByViagemIdOrderByDataHoraDesc(1L);
    }

    @Test
    @DisplayName("Deve listar entradas por tipo de gasto")
    void shouldListEntradasByTipoGasto() {
        // Given
        List<DiarioDeBordo> entradasEsperadas = Arrays.asList(entrada);
        when(diarioRepository.findByViagemIdAndTipoGastoOrderByDataHora(1L, TipoGasto.ALIMENTACAO))
                .thenReturn(entradasEsperadas);

        // When
        List<DiarioDeBordo> entradas = diarioBordoService.listarPorTipoGasto(1L, TipoGasto.ALIMENTACAO);

        // Then
        assertEquals(1, entradas.size());
        assertEquals(entrada, entradas.get(0));
        verify(diarioRepository).findByViagemIdAndTipoGastoOrderByDataHora(1L, TipoGasto.ALIMENTACAO);
    }

    @Test
    @DisplayName("Deve salvar nova entrada")
    void shouldSaveNewEntrada() {
        // Given
        DiarioDeBordo novaEntrada = new DiarioDeBordo();
        novaEntrada.setDescricao("Pedágio");
        novaEntrada.setTipoGasto(TipoGasto.PEDAGIO);
        novaEntrada.setValorGasto(15.20);

        when(diarioRepository.save(any(DiarioDeBordo.class))).thenReturn(novaEntrada);

        // When
        DiarioDeBordo entradaSalva = diarioBordoService.salvar(novaEntrada);

        // Then
        assertNotNull(entradaSalva);
        assertEquals("Pedágio", entradaSalva.getDescricao());
        assertEquals(TipoGasto.PEDAGIO, entradaSalva.getTipoGasto());
        assertEquals(15.20, entradaSalva.getValorGasto());
        verify(diarioRepository).save(novaEntrada);
    }

    @Test
    @DisplayName("Deve criar entrada de diário")
    void shouldCreateDiarioEntry() {
        // Given
        when(viagemService.buscarPorId(1L)).thenReturn(Optional.of(viagem));
        when(diarioRepository.save(any(DiarioDeBordo.class))).thenAnswer(invocation -> {
            DiarioDeBordo d = invocation.getArgument(0);
            d.setId(2L);
            return d;
        });

        // When
        DiarioDeBordo entradaCriada = diarioBordoService.criarEntrada(
                1L, "Jantar no hotel", "Hotel Copacabana Palace", 
                TipoGasto.ALIMENTACAO, 120.00, "Jantar romântico com vista para o mar"
        );

        // Then
        assertNotNull(entradaCriada);
        assertEquals("Jantar no hotel", entradaCriada.getDescricao());
        assertEquals("Hotel Copacabana Palace", entradaCriada.getLocal());
        assertEquals(TipoGasto.ALIMENTACAO, entradaCriada.getTipoGasto());
        assertEquals(120.00, entradaCriada.getValorGasto());
        assertEquals("Jantar romântico com vista para o mar", entradaCriada.getObservacoes());
        assertEquals(viagem, entradaCriada.getViagem());
        assertNotNull(entradaCriada.getDataHora());
        
        verify(viagemService).buscarPorId(1L);
        verify(diarioRepository).save(any(DiarioDeBordo.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar entrada com viagem inexistente")
    void shouldThrowExceptionWhenCreatingEntradaWithNonExistentViagem() {
        // Given
        when(viagemService.buscarPorId(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            diarioBordoService.criarEntrada(999L, "Teste", "Local", TipoGasto.OUTROS, 10.0, "");
        });

        assertEquals("Viagem não encontrada", exception.getMessage());
        verify(viagemService).buscarPorId(999L);
        verify(diarioRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve excluir entrada")
    void shouldDeleteEntrada() {
        // When
        diarioBordoService.excluir(1L);

        // Then
        verify(diarioRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Deve calcular gasto total por viagem")
    void shouldCalculateTotalExpensesByTrip() {
        // Given
        when(diarioRepository.somarGastosPorViagem(1L)).thenReturn(350.75);

        // When
        Double gastoTotal = diarioBordoService.calcularGastoTotal(1L);

        // Then
        assertEquals(350.75, gastoTotal);
        verify(diarioRepository).somarGastosPorViagem(1L);
    }

    @Test
    @DisplayName("Deve calcular gasto por tipo")
    void shouldCalculateExpensesByType() {
        // Given
        when(diarioRepository.somarGastosPorTipo(1L, TipoGasto.ALIMENTACAO)).thenReturn(150.25);

        // When
        Double gastoTipo = diarioBordoService.calcularGastoPorTipo(1L, TipoGasto.ALIMENTACAO);

        // Then
        assertEquals(150.25, gastoTipo);
        verify(diarioRepository).somarGastosPorTipo(1L, TipoGasto.ALIMENTACAO);
    }

    @Test
    @DisplayName("Deve buscar entradas por período")
    void shouldFindEntradasByPeriod() {
        // Given
        LocalDateTime inicio = LocalDateTime.of(2024, 1, 1, 0, 0);
        LocalDateTime fim = LocalDateTime.of(2024, 1, 31, 23, 59);
        List<DiarioDeBordo> entradasEsperadas = Arrays.asList(entrada);
        when(diarioRepository.findByViagemIdAndDataHoraBetweenOrderByDataHora(1L, inicio, fim))
                .thenReturn(entradasEsperadas);

        // When
        List<DiarioDeBordo> entradas = diarioBordoService.buscarPorPeriodo(1L, inicio, fim);

        // Then
        assertEquals(1, entradas.size());
        assertEquals(entrada, entradas.get(0));
        verify(diarioRepository).findByViagemIdAndDataHoraBetweenOrderByDataHora(1L, inicio, fim);
    }

    @Test
    @DisplayName("Deve buscar entradas por local")
    void shouldFindEntradasByLocal() {
        // Given
        List<DiarioDeBordo> entradasEsperadas = Arrays.asList(entrada);
        when(diarioRepository.findByViagemIdAndLocalContainingIgnoreCaseOrderByDataHora(1L, "Restaurante"))
                .thenReturn(entradasEsperadas);

        // When
        List<DiarioDeBordo> entradas = diarioBordoService.buscarPorLocal(1L, "Restaurante");

        // Then
        assertEquals(1, entradas.size());
        assertEquals(entrada, entradas.get(0));
        verify(diarioRepository).findByViagemIdAndLocalContainingIgnoreCaseOrderByDataHora(1L, "Restaurante");
    }

    @Test
    @DisplayName("Deve contar entradas por viagem")
    void shouldCountEntradasByViagem() {
        // Given
        when(diarioRepository.countByViagemId(1L)).thenReturn(8L);

        // When
        long count = diarioBordoService.contarEntradas(1L);

        // Then
        assertEquals(8L, count);
        verify(diarioRepository).countByViagemId(1L);
    }

    @Test
    @DisplayName("Deve contar entradas por tipo de gasto")
    void shouldCountEntradasByTipoGasto() {
        // Given
        when(diarioRepository.countByViagemIdAndTipoGasto(1L, TipoGasto.ALIMENTACAO)).thenReturn(3L);

        // When
        long count = diarioBordoService.contarPorTipoGasto(1L, TipoGasto.ALIMENTACAO);

        // Then
        assertEquals(3L, count);
        verify(diarioRepository).countByViagemIdAndTipoGasto(1L, TipoGasto.ALIMENTACAO);
    }

    @Test
    @DisplayName("Deve calcular média de gastos por entrada")
    void shouldCalculateAverageExpensePerEntry() {
        // Given
        when(diarioRepository.somarGastosPorViagem(1L)).thenReturn(300.0);
        when(diarioRepository.countByViagemId(1L)).thenReturn(6L);

        // When
        Double mediaGasto = diarioBordoService.calcularMediaGastoPorEntrada(1L);

        // Then
        assertEquals(50.0, mediaGasto); // 300 / 6 = 50
        verify(diarioRepository).somarGastosPorViagem(1L);
        verify(diarioRepository).countByViagemId(1L);
    }

    @Test
    @DisplayName("Deve retornar 0 na média quando não há entradas")
    void shouldReturnZeroAverageWhenNoEntries() {
        // Given
        when(diarioRepository.countByViagemId(1L)).thenReturn(0L);

        // When
        Double mediaGasto = diarioBordoService.calcularMediaGastoPorEntrada(1L);

        // Then
        assertEquals(0.0, mediaGasto);
        verify(diarioRepository).countByViagemId(1L);
        verify(diarioRepository, never()).somarGastosPorViagem(any());
    }

    @Test
    @DisplayName("Deve buscar maior gasto da viagem")
    void shouldFindHighestExpense() {
        // Given
        when(diarioRepository.findFirstByViagemIdOrderByValorGastoDesc(1L))
                .thenReturn(Optional.of(entrada));

        // When
        Optional<DiarioDeBordo> maiorGasto = diarioBordoService.buscarMaiorGasto(1L);

        // Then
        assertTrue(maiorGasto.isPresent());
        assertEquals(entrada, maiorGasto.get());
        verify(diarioRepository).findFirstByViagemIdOrderByValorGastoDesc(1L);
    }

    @Test
    @DisplayName("Deve buscar menor gasto da viagem")
    void shouldFindLowestExpense() {
        // Given
        when(diarioRepository.findFirstByViagemIdOrderByValorGastoAsc(1L))
                .thenReturn(Optional.of(entrada));

        // When
        Optional<DiarioDeBordo> menorGasto = diarioBordoService.buscarMenorGasto(1L);

        // Then
        assertTrue(menorGasto.isPresent());
        assertEquals(entrada, menorGasto.get());
        verify(diarioRepository).findFirstByViagemIdOrderByValorGastoAsc(1L);
    }

    @Test
    @DisplayName("Deve listar gastos acima do valor")
    void shouldListExpensesAboveValue() {
        // Given
        List<DiarioDeBordo> gastosCaros = Arrays.asList(entrada);
        when(diarioRepository.findByViagemIdAndValorGastoGreaterThanOrderByValorGastoDesc(1L, 40.0))
                .thenReturn(gastosCaros);

        // When
        List<DiarioDeBordo> entradas = diarioBordoService.listarGastosAcimaDoValor(1L, 40.0);

        // Then
        assertEquals(1, entradas.size());
        assertTrue(entradas.get(0).getValorGasto() > 40.0);
        verify(diarioRepository).findByViagemIdAndValorGastoGreaterThanOrderByValorGastoDesc(1L, 40.0);
    }

    @Test
    @DisplayName("Deve gerar relatório de gastos por categoria")
    void shouldGenerateExpenseReportByCategory() {
        // Given
        Object[] relatorio1 = {TipoGasto.ALIMENTACAO, 5L, 200.50};
        Object[] relatorio2 = {TipoGasto.HOSPEDAGEM, 2L, 350.00};
        List<Object[]> resultados = Arrays.asList(relatorio1, relatorio2);
        
        when(diarioRepository.gerarRelatorioGastosPorTipo(1L)).thenReturn(resultados);

        // When
        List<Object[]> relatorio = diarioBordoService.gerarRelatorioGastosPorCategoria(1L);

        // Then
        assertEquals(2, relatorio.size());
        assertEquals(TipoGasto.ALIMENTACAO, relatorio.get(0)[0]);
        assertEquals(5L, relatorio.get(0)[1]);
        assertEquals(200.50, relatorio.get(0)[2]);
        verify(diarioRepository).gerarRelatorioGastosPorTipo(1L);
    }

    @Test
    @DisplayName("Deve duplicar entrada de diário")
    void shouldDuplicateDiarioEntry() {
        // Given
        when(diarioRepository.findById(1L)).thenReturn(Optional.of(entrada));
        when(diarioRepository.save(any(DiarioDeBordo.class))).thenAnswer(invocation -> {
            DiarioDeBordo d = invocation.getArgument(0);
            d.setId(2L);
            return d;
        });

        // When
        DiarioDeBordo entradaDuplicada = diarioBordoService.duplicarEntrada(1L);

        // Then
        assertNotNull(entradaDuplicada);
        assertEquals(entrada.getDescricao(), entradaDuplicada.getDescricao());
        assertEquals(entrada.getLocal(), entradaDuplicada.getLocal());
        assertEquals(entrada.getTipoGasto(), entradaDuplicada.getTipoGasto());
        assertEquals(entrada.getValorGasto(), entradaDuplicada.getValorGasto());
        assertEquals(entrada.getObservacoes(), entradaDuplicada.getObservacoes());
        assertEquals(entrada.getViagem(), entradaDuplicada.getViagem());
        assertNotNull(entradaDuplicada.getDataHora()); // Nova data/hora
        
        verify(diarioRepository).findById(1L);
        verify(diarioRepository).save(any(DiarioDeBordo.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao duplicar entrada inexistente")
    void shouldThrowExceptionWhenDuplicatingNonExistentEntry() {
        // Given
        when(diarioRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            diarioBordoService.duplicarEntrada(999L);
        });

        assertEquals("Entrada não encontrada", exception.getMessage());
        verify(diarioRepository).findById(999L);
        verify(diarioRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve atualizar valor do gasto")
    void shouldUpdateExpenseValue() {
        // Given
        when(diarioRepository.findById(1L)).thenReturn(Optional.of(entrada));
        when(diarioRepository.save(any(DiarioDeBordo.class))).thenReturn(entrada);

        // When
        DiarioDeBordo entradaAtualizada = diarioBordoService.atualizarValorGasto(1L, 55.75);

        // Then
        assertEquals(55.75, entradaAtualizada.getValorGasto());
        verify(diarioRepository).findById(1L);
        verify(diarioRepository).save(entrada);
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar valor de entrada inexistente")
    void shouldThrowExceptionWhenUpdatingValueOfNonExistentEntry() {
        // Given
        when(diarioRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            diarioBordoService.atualizarValorGasto(999L, 50.0);
        });

        assertEquals("Entrada não encontrada", exception.getMessage());
        verify(diarioRepository).findById(999L);
        verify(diarioRepository, never()).save(any());
    }
}