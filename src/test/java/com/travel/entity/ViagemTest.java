package com.travel.entity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Viagem Entity Tests")
class ViagemTest {

    private Viagem viagem;

    @BeforeEach
    void setUp() {
        viagem = new Viagem();
    }

    @Test
    @DisplayName("Deve criar uma viagem com construtor padrão")
    void shouldCreateViagemWithDefaultConstructor() {
        assertNotNull(viagem);
        assertNotNull(viagem.getDataCriacao());
        assertEquals(Viagem.StatusViagem.PLANEJAMENTO, viagem.getStatus());
        assertNotNull(viagem.getParadas());
        assertNotNull(viagem.getAbastecimentos());
        assertNotNull(viagem.getChecklist());
        assertNotNull(viagem.getDiarios());
        assertTrue(viagem.getParadas().isEmpty());
    }

    @Test
    @DisplayName("Deve criar uma viagem com construtor parametrizado")
    void shouldCreateViagemWithParameterizedConstructor() {
        String origem = "São Paulo/SP";
        String destino = "Rio de Janeiro/RJ";
        Double consumoMedio = 12.5;
        Double precoCombustivel = 5.89;

        Viagem viagemParametrizada = new Viagem(origem, destino, consumoMedio, precoCombustivel);

        assertEquals(origem, viagemParametrizada.getOrigem());
        assertEquals(destino, viagemParametrizada.getDestino());
        assertEquals(consumoMedio, viagemParametrizada.getConsumoMedio());
        assertEquals(precoCombustivel, viagemParametrizada.getPrecoCombustivel());
        assertNotNull(viagemParametrizada.getDataCriacao());
        assertEquals(Viagem.StatusViagem.PLANEJAMENTO, viagemParametrizada.getStatus());
    }

    @Test
    @DisplayName("Deve calcular custo estimado corretamente")
    void shouldCalculateCustoEstimadoCorrectly() {
        viagem.setDistanciaKm(400.0);
        viagem.setConsumoMedio(10.0);
        viagem.setPrecoCombustivel(6.0);

        viagem.calcularCustoEstimado();

        // 400 km / 10 km/l = 40 litros
        // 40 litros * R$ 6.00 = R$ 240.00
        assertEquals(240.0, viagem.getCustoEstimado(), 0.01);
    }

    @Test
    @DisplayName("Não deve calcular custo estimado com valores nulos")
    void shouldNotCalculateCustoEstimadoWithNullValues() {
        viagem.setDistanciaKm(400.0);
        viagem.setConsumoMedio(null);
        viagem.setPrecoCombustivel(6.0);

        viagem.calcularCustoEstimado();

        assertNull(viagem.getCustoEstimado());
    }

    @Test
    @DisplayName("Deve definir e obter origem corretamente")
    void shouldSetAndGetOrigemCorrectly() {
        String origem = "Brasília/DF";
        viagem.setOrigem(origem);
        assertEquals(origem, viagem.getOrigem());
    }

    @Test
    @DisplayName("Deve definir e obter destino corretamente")
    void shouldSetAndGetDestinoCorrectly() {
        String destino = "Salvador/BA";
        viagem.setDestino(destino);
        assertEquals(destino, viagem.getDestino());
    }

    @Test
    @DisplayName("Deve definir e obter distância corretamente")
    void shouldSetAndGetDistanciaKmCorrectly() {
        Double distancia = 1500.75;
        viagem.setDistanciaKm(distancia);
        assertEquals(distancia, viagem.getDistanciaKm());
    }

    @Test
    @DisplayName("Deve definir e obter consumo médio corretamente")
    void shouldSetAndGetConsumoMedioCorrectly() {
        Double consumo = 14.8;
        viagem.setConsumoMedio(consumo);
        assertEquals(consumo, viagem.getConsumoMedio());
    }

    @Test
    @DisplayName("Deve definir e obter preço do combustível corretamente")
    void shouldSetAndGetPrecoCombustivelCorrectly() {
        Double preco = 5.95;
        viagem.setPrecoCombustivel(preco);
        assertEquals(preco, viagem.getPrecoCombustivel());
    }

    @Test
    @DisplayName("Deve definir e obter tempo estimado corretamente")
    void shouldSetAndGetTempoEstimadoHorasCorrectly() {
        Double tempo = 8.5;
        viagem.setTempoEstimadoHoras(tempo);
        assertEquals(tempo, viagem.getTempoEstimadoHoras());
    }

    @Test
    @DisplayName("Deve definir e obter status corretamente")
    void shouldSetAndGetStatusCorrectly() {
        viagem.setStatus(Viagem.StatusViagem.EM_ANDAMENTO);
        assertEquals(Viagem.StatusViagem.EM_ANDAMENTO, viagem.getStatus());

        viagem.setStatus(Viagem.StatusViagem.CONCLUIDA);
        assertEquals(Viagem.StatusViagem.CONCLUIDA, viagem.getStatus());

        viagem.setStatus(Viagem.StatusViagem.CANCELADA);
        assertEquals(Viagem.StatusViagem.CANCELADA, viagem.getStatus());
    }

    @Test
    @DisplayName("Deve definir e obter datas corretamente")
    void shouldSetAndGetDatesCorrectly() {
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime inicio = agora.plusDays(1);
        LocalDateTime fim = agora.plusDays(5);

        viagem.setDataCriacao(agora);
        viagem.setDataInicio(inicio);
        viagem.setDataFim(fim);

        assertEquals(agora, viagem.getDataCriacao());
        assertEquals(inicio, viagem.getDataInicio());
        assertEquals(fim, viagem.getDataFim());
    }

    @Test
    @DisplayName("Deve definir e obter ID corretamente")
    void shouldSetAndGetIdCorrectly() {
        Long id = 123L;
        viagem.setId(id);
        assertEquals(id, viagem.getId());
    }

    @Test
    @DisplayName("Deve inicializar listas vazias")
    void shouldInitializeEmptyLists() {
        assertNotNull(viagem.getParadas());
        assertNotNull(viagem.getAbastecimentos());
        assertNotNull(viagem.getChecklist());
        assertNotNull(viagem.getDiarios());

        assertTrue(viagem.getParadas().isEmpty());
        assertTrue(viagem.getAbastecimentos().isEmpty());
        assertTrue(viagem.getChecklist().isEmpty());
        assertTrue(viagem.getDiarios().isEmpty());
    }

    @Test
    @DisplayName("Deve testar enum StatusViagem")
    void shouldTestStatusViagemEnum() {
        assertEquals(4, Viagem.StatusViagem.values().length);
        
        assertTrue(java.util.Arrays.asList(Viagem.StatusViagem.values())
                .contains(Viagem.StatusViagem.PLANEJAMENTO));
        assertTrue(java.util.Arrays.asList(Viagem.StatusViagem.values())
                .contains(Viagem.StatusViagem.EM_ANDAMENTO));
        assertTrue(java.util.Arrays.asList(Viagem.StatusViagem.values())
                .contains(Viagem.StatusViagem.CONCLUIDA));
        assertTrue(java.util.Arrays.asList(Viagem.StatusViagem.values())
                .contains(Viagem.StatusViagem.CANCELADA));
    }

    @Test
    @DisplayName("Deve calcular custo com valores decimais precisos")
    void shouldCalculateCustoWithPreciseDecimals() {
        viagem.setDistanciaKm(437.6);
        viagem.setConsumoMedio(12.3);
        viagem.setPrecoCombustivel(5.847);

        viagem.calcularCustoEstimado();

        // 437.6 / 12.3 = 35.577... litros
        // 35.577... * 5.847 = 208.088... reais
        assertNotNull(viagem.getCustoEstimado());
        assertTrue(viagem.getCustoEstimado() > 208.0);
        assertTrue(viagem.getCustoEstimado() < 209.0);
    }

    @Test
    @DisplayName("Deve lidar com consumo zero")
    void shouldHandleZeroConsumo() {
        viagem.setDistanciaKm(400.0);
        viagem.setConsumoMedio(0.0);
        viagem.setPrecoCombustivel(6.0);

        // Não deve calcular com consumo zero (evita divisão por zero)
        viagem.calcularCustoEstimado();

        // O método não deveria calcular com consumo zero
        assertNull(viagem.getCustoEstimado());
    }
}