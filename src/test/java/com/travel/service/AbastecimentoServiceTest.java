package com.travel.service;

import com.travel.entity.Abastecimento;
import com.travel.entity.Viagem;
import com.travel.repository.AbastecimentoRepository;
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
@DisplayName("AbastecimentoService Unit Tests")
class AbastecimentoServiceTest {

    @Mock
    private AbastecimentoRepository abastecimentoRepository;

    @Mock
    private ViagemService viagemService;

    @InjectMocks
    private AbastecimentoService abastecimentoService;

    private Viagem viagem;
    private Abastecimento abastecimento;

    @BeforeEach
    void setUp() {
        viagem = new Viagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        viagem.setId(1L);

        abastecimento = new Abastecimento();
        abastecimento.setId(1L);
        abastecimento.setViagem(viagem);
        abastecimento.setLocal("Posto Shell - Volta Redonda/RJ");
        abastecimento.setLitros(45.5);
        abastecimento.setPrecoLitro(5.89);
        abastecimento.setValorTotal(268.0);
        abastecimento.setKmOdometro(85000);
        abastecimento.setDataHora(LocalDateTime.now());
        abastecimento.setTanqueCheio(true);
    }

    @Test
    @DisplayName("Deve listar todos os abastecimentos")
    void shouldListAllAbastecimentos() {
        // Given
        List<Abastecimento> abastecimentosEsperados = Arrays.asList(abastecimento);
        when(abastecimentoRepository.findAll()).thenReturn(abastecimentosEsperados);

        // When
        List<Abastecimento> abastecimentos = abastecimentoService.listarTodos();

        // Then
        assertEquals(1, abastecimentos.size());
        assertEquals(abastecimento, abastecimentos.get(0));
        verify(abastecimentoRepository).findAll();
    }

    @Test
    @DisplayName("Deve buscar abastecimento por ID")
    void shouldFindAbastecimentoById() {
        // Given
        when(abastecimentoRepository.findById(1L)).thenReturn(Optional.of(abastecimento));

        // When
        Optional<Abastecimento> resultado = abastecimentoService.buscarPorId(1L);

        // Then
        assertTrue(resultado.isPresent());
        assertEquals(abastecimento, resultado.get());
        verify(abastecimentoRepository).findById(1L);
    }

    @Test
    @DisplayName("Deve retornar Optional vazio quando abastecimento não existe")
    void shouldReturnEmptyOptionalWhenAbastecimentoNotExists() {
        // Given
        when(abastecimentoRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        Optional<Abastecimento> resultado = abastecimentoService.buscarPorId(999L);

        // Then
        assertFalse(resultado.isPresent());
        verify(abastecimentoRepository).findById(999L);
    }

    @Test
    @DisplayName("Deve listar abastecimentos por viagem")
    void shouldListAbastecimentosByViagem() {
        // Given
        List<Abastecimento> abastecimentosEsperados = Arrays.asList(abastecimento);
        when(abastecimentoRepository.findByViagemIdOrderByDataHoraDesc(1L)).thenReturn(abastecimentosEsperados);

        // When
        List<Abastecimento> abastecimentos = abastecimentoService.listarPorViagem(1L);

        // Then
        assertEquals(1, abastecimentos.size());
        assertEquals(abastecimento, abastecimentos.get(0));
        verify(abastecimentoRepository).findByViagemIdOrderByDataHoraDesc(1L);
    }

    @Test
    @DisplayName("Deve salvar novo abastecimento")
    void shouldSaveNewAbastecimento() {
        // Given
        Abastecimento novoAbastecimento = new Abastecimento();
        novoAbastecimento.setLocal("Posto BR");
        novoAbastecimento.setLitros(50.0);
        novoAbastecimento.setPrecoLitro(5.95);

        when(abastecimentoRepository.save(any(Abastecimento.class))).thenReturn(novoAbastecimento);

        // When
        Abastecimento abastecimentoSalvo = abastecimentoService.salvar(novoAbastecimento);

        // Then
        assertNotNull(abastecimentoSalvo);
        assertEquals("Posto BR", abastecimentoSalvo.getLocal());
        assertEquals(50.0, abastecimentoSalvo.getLitros());
        verify(abastecimentoRepository).save(novoAbastecimento);
    }

    @Test
    @DisplayName("Deve criar abastecimento com cálculos automáticos")
    void shouldCreateAbastecimentoWithAutomaticCalculations() {
        // Given
        when(viagemService.buscarPorId(1L)).thenReturn(Optional.of(viagem));
        when(abastecimentoRepository.save(any(Abastecimento.class))).thenAnswer(invocation -> {
            Abastecimento a = invocation.getArgument(0);
            a.setId(2L);
            return a;
        });

        // When
        Abastecimento abastecimentoCriado = abastecimentoService.criarAbastecimento(
                1L, "Posto Ipiranga", 40.0, 6.10, 85200, true, "Tanque completo"
        );

        // Then
        assertNotNull(abastecimentoCriado);
        assertEquals("Posto Ipiranga", abastecimentoCriado.getLocal());
        assertEquals(40.0, abastecimentoCriado.getLitros());
        assertEquals(6.10, abastecimentoCriado.getPrecoLitro());
        assertEquals(244.0, abastecimentoCriado.getValorTotal()); // 40 * 6.10
        assertEquals(85200, abastecimentoCriado.getKmOdometro());
        assertTrue(abastecimentoCriado.isTanqueCheio());
        assertEquals("Tanque completo", abastecimentoCriado.getObservacoes());
        assertNotNull(abastecimentoCriado.getDataHora());
        
        verify(viagemService).buscarPorId(1L);
        verify(abastecimentoRepository).save(any(Abastecimento.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar abastecimento com viagem inexistente")
    void shouldThrowExceptionWhenCreatingAbastecimentoWithNonExistentViagem() {
        // Given
        when(viagemService.buscarPorId(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            abastecimentoService.criarAbastecimento(999L, "Posto", 40.0, 6.0, 85000, true, "");
        });

        assertEquals("Viagem não encontrada", exception.getMessage());
        verify(viagemService).buscarPorId(999L);
        verify(abastecimentoRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve excluir abastecimento")
    void shouldDeleteAbastecimento() {
        // When
        abastecimentoService.excluir(1L);

        // Then
        verify(abastecimentoRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Deve calcular consumo médio da viagem")
    void shouldCalculateAverageConsumption() {
        // Given
        Abastecimento primeiro = new Abastecimento();
        primeiro.setKmOdometro(84500);
        primeiro.setLitros(45.0);
        primeiro.setTanqueCheio(true);

        Abastecimento segundo = new Abastecimento();
        segundo.setKmOdometro(85000);
        segundo.setLitros(40.0);
        segundo.setTanqueCheio(true);

        List<Abastecimento> abastecimentos = Arrays.asList(primeiro, segundo);
        when(abastecimentoRepository.findByViagemIdAndTanqueCheioTrueOrderByKmOdometro(1L))
                .thenReturn(abastecimentos);

        // When
        Double consumoMedio = abastecimentoService.calcularConsumoMedio(1L);

        // Then
        assertEquals(12.5, consumoMedio); // 500 km / 40 litros = 12.5 km/l
        verify(abastecimentoRepository).findByViagemIdAndTanqueCheioTrueOrderByKmOdometro(1L);
    }

    @Test
    @DisplayName("Deve retornar null quando não há dados suficientes para calcular consumo")
    void shouldReturnNullWhenNotEnoughDataForConsumption() {
        // Given
        List<Abastecimento> abastecimentos = Arrays.asList(abastecimento); // Apenas um
        when(abastecimentoRepository.findByViagemIdAndTanqueCheioTrueOrderByKmOdometro(1L))
                .thenReturn(abastecimentos);

        // When
        Double consumoMedio = abastecimentoService.calcularConsumoMedio(1L);

        // Then
        assertNull(consumoMedio);
        verify(abastecimentoRepository).findByViagemIdAndTanqueCheioTrueOrderByKmOdometro(1L);
    }

    @Test
    @DisplayName("Deve calcular gasto total em combustível")
    void shouldCalculateTotalFuelExpense() {
        // Given
        when(abastecimentoRepository.somarValorTotalPorViagem(1L)).thenReturn(500.75);

        // When
        Double gastoTotal = abastecimentoService.calcularGastoTotal(1L);

        // Then
        assertEquals(500.75, gastoTotal);
        verify(abastecimentoRepository).somarValorTotalPorViagem(1L);
    }

    @Test
    @DisplayName("Deve buscar último abastecimento da viagem")
    void shouldFindLastAbastecimento() {
        // Given
        when(abastecimentoRepository.findFirstByViagemIdOrderByDataHoraDesc(1L))
                .thenReturn(Optional.of(abastecimento));

        // When
        Optional<Abastecimento> ultimo = abastecimentoService.buscarUltimoAbastecimento(1L);

        // Then
        assertTrue(ultimo.isPresent());
        assertEquals(abastecimento, ultimo.get());
        verify(abastecimentoRepository).findFirstByViagemIdOrderByDataHoraDesc(1L);
    }

    @Test
    @DisplayName("Deve calcular quilometragem total da viagem")
    void shouldCalculateTotalMileage() {
        // Given
        when(abastecimentoRepository.findKmMinMaxByViagem(1L)).thenReturn(new Object[]{84500, 85000});

        // When
        Integer quilometragemTotal = abastecimentoService.calcularQuilometragemTotal(1L);

        // Then
        assertEquals(500, quilometragemTotal); // 85000 - 84500
        verify(abastecimentoRepository).findKmMinMaxByViagem(1L);
    }

    @Test
    @DisplayName("Deve retornar 0 quando não há dados de quilometragem")
    void shouldReturnZeroWhenNoMileageData() {
        // Given
        when(abastecimentoRepository.findKmMinMaxByViagem(1L)).thenReturn(null);

        // When
        Integer quilometragemTotal = abastecimentoService.calcularQuilometragemTotal(1L);

        // Then
        assertEquals(0, quilometragemTotal);
        verify(abastecimentoRepository).findKmMinMaxByViagem(1L);
    }

    @Test
    @DisplayName("Deve calcular preço médio do combustível")
    void shouldCalculateAverageFuelPrice() {
        // Given
        when(abastecimentoRepository.calcularPrecoMedioPorViagem(1L)).thenReturn(5.95);

        // When
        Double precoMedio = abastecimentoService.calcularPrecoMedio(1L);

        // Then
        assertEquals(5.95, precoMedio);
        verify(abastecimentoRepository).calcularPrecoMedioPorViagem(1L);
    }

    @Test
    @DisplayName("Deve buscar abastecimentos por período")
    void shouldFindAbastecimentosByPeriod() {
        // Given
        LocalDateTime inicio = LocalDateTime.of(2024, 1, 1, 0, 0);
        LocalDateTime fim = LocalDateTime.of(2024, 1, 31, 23, 59);
        List<Abastecimento> abastecimentosEsperados = Arrays.asList(abastecimento);
        when(abastecimentoRepository.findByViagemIdAndDataHoraBetweenOrderByDataHora(1L, inicio, fim))
                .thenReturn(abastecimentosEsperados);

        // When
        List<Abastecimento> abastecimentos = abastecimentoService.buscarPorPeriodo(1L, inicio, fim);

        // Then
        assertEquals(1, abastecimentos.size());
        assertEquals(abastecimento, abastecimentos.get(0));
        verify(abastecimentoRepository).findByViagemIdAndDataHoraBetweenOrderByDataHora(1L, inicio, fim);
    }

    @Test
    @DisplayName("Deve contar abastecimentos por viagem")
    void shouldCountAbastecimentosByViagem() {
        // Given
        when(abastecimentoRepository.countByViagemId(1L)).thenReturn(5L);

        // When
        long count = abastecimentoService.contarPorViagem(1L);

        // Then
        assertEquals(5L, count);
        verify(abastecimentoRepository).countByViagemId(1L);
    }

    @Test
    @DisplayName("Deve calcular autonomia atual")
    void shouldCalculateCurrentAutonomy() {
        // Given
        Abastecimento penultimo = new Abastecimento();
        penultimo.setKmOdometro(84500);
        penultimo.setLitros(45.0);
        penultimo.setTanqueCheio(true);

        Abastecimento ultimo = new Abastecimento();
        ultimo.setKmOdometro(85000);
        ultimo.setLitros(40.0);
        ultimo.setTanqueCheio(true);

        when(abastecimentoRepository.findTop2ByViagemIdAndTanqueCheioTrueOrderByDataHoraDesc(1L))
                .thenReturn(Arrays.asList(ultimo, penultimo));

        // When
        Double autonomia = abastecimentoService.calcularAutonomiaAtual(1L);

        // Then
        assertEquals(12.5, autonomia); // 500 km / 40 litros = 12.5 km/l
        verify(abastecimentoRepository).findTop2ByViagemIdAndTanqueCheioTrueOrderByDataHoraDesc(1L);
    }

    @Test
    @DisplayName("Deve retornar null quando não há dados suficientes para autonomia")
    void shouldReturnNullWhenNotEnoughDataForAutonomy() {
        // Given
        when(abastecimentoRepository.findTop2ByViagemIdAndTanqueCheioTrueOrderByDataHoraDesc(1L))
                .thenReturn(Arrays.asList(abastecimento)); // Apenas um

        // When
        Double autonomia = abastecimentoService.calcularAutonomiaAtual(1L);

        // Then
        assertNull(autonomia);
        verify(abastecimentoRepository).findTop2ByViagemIdAndTanqueCheioTrueOrderByDataHoraDesc(1L);
    }

    @Test
    @DisplayName("Deve validar abastecimento antes de salvar")
    void shouldValidateAbastecimentoBeforeSave() {
        // Given
        Abastecimento abastecimentoInvalido = new Abastecimento();
        abastecimentoInvalido.setLitros(-10.0); // Valor inválido

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            abastecimentoService.validarAbastecimento(abastecimentoInvalido);
        });

        assertEquals("Litros deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve validar preço por litro")
    void shouldValidatePrecoLitro() {
        // Given
        Abastecimento abastecimentoInvalido = new Abastecimento();
        abastecimentoInvalido.setLitros(40.0);
        abastecimentoInvalido.setPrecoLitro(-5.0); // Valor inválido

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            abastecimentoService.validarAbastecimento(abastecimentoInvalido);
        });

        assertEquals("Preço por litro deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve validar quilometragem do odômetro")
    void shouldValidateKmOdometro() {
        // Given
        Abastecimento abastecimentoInvalido = new Abastecimento();
        abastecimentoInvalido.setLitros(40.0);
        abastecimentoInvalido.setPrecoLitro(6.0);
        abastecimentoInvalido.setKmOdometro(-1000); // Valor inválido

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            abastecimentoService.validarAbastecimento(abastecimentoInvalido);
        });

        assertEquals("Quilometragem do odômetro deve ser maior ou igual a zero", exception.getMessage());
    }
}