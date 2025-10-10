package com.travel.entity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("DiarioDeBordo Entity Tests")
class DiarioDeBordoTest {

    private DiarioDeBordo diarioDeBordo;
    private Viagem viagem;

    @BeforeEach
    void setUp() {
        diarioDeBordo = new DiarioDeBordo();
        viagem = new Viagem();
        viagem.setId(1L);
    }

    @Test
    @DisplayName("Deve criar um diário de bordo com construtor padrão")
    void shouldCreateDiarioDeBordoWithDefaultConstructor() {
        assertNotNull(diarioDeBordo);
        assertNotNull(diarioDeBordo.getDataCriacao());
        assertEquals(DiarioDeBordo.TipoEntrada.MANUAL, diarioDeBordo.getTipoEntrada());
    }

    @Test
    @DisplayName("Deve criar um diário de bordo com construtor parametrizado")
    void shouldCreateDiarioDeBordoWithParameterizedConstructor() {
        String cidadeAtual = "Ribeirão Preto/SP";
        String observacoes = "Parada para almoço na cidade";

        DiarioDeBordo diarioParam = new DiarioDeBordo(cidadeAtual, observacoes);

        assertEquals(cidadeAtual, diarioParam.getCidadeAtual());
        assertEquals(observacoes, diarioParam.getObservacoes());
        assertNotNull(diarioParam.getDataHora());
        assertNotNull(diarioParam.getDataCriacao());
        assertEquals(DiarioDeBordo.TipoEntrada.MANUAL, diarioParam.getTipoEntrada());
    }

    @Test
    @DisplayName("Deve definir data/hora atual automaticamente no construtor parametrizado")
    void shouldSetCurrentDateTimeAutomaticallyInParameterizedConstructor() {
        LocalDateTime antes = LocalDateTime.now();
        DiarioDeBordo diario = new DiarioDeBordo("São Paulo", "Teste");
        LocalDateTime depois = LocalDateTime.now();

        assertNotNull(diario.getDataHora());
        assertTrue(diario.getDataHora().isAfter(antes.minusSeconds(1)));
        assertTrue(diario.getDataHora().isBefore(depois.plusSeconds(1)));
    }

    @Test
    @DisplayName("Deve definir e obter viagem corretamente")
    void shouldSetAndGetViagemCorrectly() {
        diarioDeBordo.setViagem(viagem);
        assertEquals(viagem, diarioDeBordo.getViagem());
    }

    @Test
    @DisplayName("Deve definir e obter data/hora corretamente")
    void shouldSetAndGetDataHoraCorrectly() {
        LocalDateTime dataHora = LocalDateTime.of(2024, 1, 15, 14, 30, 45);
        diarioDeBordo.setDataHora(dataHora);
        assertEquals(dataHora, diarioDeBordo.getDataHora());
    }

    @Test
    @DisplayName("Deve definir e obter cidade atual corretamente")
    void shouldSetAndGetCidadeAtualCorrectly() {
        String cidade = "Governador Valadares/MG";
        diarioDeBordo.setCidadeAtual(cidade);
        assertEquals(cidade, diarioDeBordo.getCidadeAtual());
    }

    @Test
    @DisplayName("Deve definir e obter quilometragem corretamente")
    void shouldSetAndGetQuilometragemCorrectly() {
        Double quilometragem = 125847.3;
        diarioDeBordo.setQuilometragem(quilometragem);
        assertEquals(quilometragem, diarioDeBordo.getQuilometragem());
    }

    @Test
    @DisplayName("Deve definir e obter observações corretamente")
    void shouldSetAndGetObservacoesCorrectly() {
        String observacoes = "Estrada em boas condições. Paisagem muito bonita após a chuva. Paramos para fotos.";
        diarioDeBordo.setObservacoes(observacoes);
        assertEquals(observacoes, diarioDeBordo.getObservacoes());
    }

    @Test
    @DisplayName("Deve definir e obter condições climáticas corretamente")
    void shouldSetAndGetCondicaoClimaCorrectly() {
        String clima = "Parcialmente nublado com chuva leve";
        diarioDeBordo.setCondicaoClima(clima);
        assertEquals(clima, diarioDeBordo.getCondicaoClima());
    }

    @Test
    @DisplayName("Deve definir e obter condições da estrada corretamente")
    void shouldSetAndGetCondicaoEstradaCorrectly() {
        String estrada = "Boa - pista dupla, sem buracos";
        diarioDeBordo.setCondicaoEstrada(estrada);
        assertEquals(estrada, diarioDeBordo.getCondicaoEstrada());
    }

    @Test
    @DisplayName("Deve definir e obter coordenadas corretamente")
    void shouldSetAndGetCoordinatesCorrectly() {
        Double latitude = -19.9167;
        Double longitude = -43.9345;

        diarioDeBordo.setLatitude(latitude);
        diarioDeBordo.setLongitude(longitude);

        assertEquals(latitude, diarioDeBordo.getLatitude());
        assertEquals(longitude, diarioDeBordo.getLongitude());
    }

    @Test
    @DisplayName("Deve definir e obter velocidade média corretamente")
    void shouldSetAndGetVelocidadeMediaCorrectly() {
        Double velocidade = 85.5;
        diarioDeBordo.setVelocidadeMedia(velocidade);
        assertEquals(velocidade, diarioDeBordo.getVelocidadeMedia());
    }

    @Test
    @DisplayName("Deve definir e obter tempo de viagem corretamente")
    void shouldSetAndGetTempoViagemHorasCorrectly() {
        Double tempo = 4.75; // 4h45min
        diarioDeBordo.setTempoViagemHoras(tempo);
        assertEquals(tempo, diarioDeBordo.getTempoViagemHoras());
    }

    @Test
    @DisplayName("Deve definir e obter tipo de entrada corretamente")
    void shouldSetAndGetTipoEntradaCorrectly() {
        diarioDeBordo.setTipoEntrada(DiarioDeBordo.TipoEntrada.GPS);
        assertEquals(DiarioDeBordo.TipoEntrada.GPS, diarioDeBordo.getTipoEntrada());

        diarioDeBordo.setTipoEntrada(DiarioDeBordo.TipoEntrada.AUTOMATICA);
        assertEquals(DiarioDeBordo.TipoEntrada.AUTOMATICA, diarioDeBordo.getTipoEntrada());
    }

    @Test
    @DisplayName("Deve testar enum TipoEntrada")
    void shouldTestTipoEntradaEnum() {
        assertEquals(3, DiarioDeBordo.TipoEntrada.values().length);
        
        assertEquals("Manual", DiarioDeBordo.TipoEntrada.MANUAL.getDescricao());
        assertEquals("Automática", DiarioDeBordo.TipoEntrada.AUTOMATICA.getDescricao());
        assertEquals("GPS", DiarioDeBordo.TipoEntrada.GPS.getDescricao());
    }

    @Test
    @DisplayName("Deve definir e obter ID corretamente")
    void shouldSetAndGetIdCorrectly() {
        Long id = 456L;
        diarioDeBordo.setId(id);
        assertEquals(id, diarioDeBordo.getId());
    }

    @Test
    @DisplayName("Deve definir data de criação automaticamente")
    void shouldSetDataCriacaoAutomatically() {
        LocalDateTime antes = LocalDateTime.now();
        DiarioDeBordo diario = new DiarioDeBordo();
        LocalDateTime depois = LocalDateTime.now();

        assertNotNull(diario.getDataCriacao());
        assertTrue(diario.getDataCriacao().isAfter(antes.minusSeconds(1)));
        assertTrue(diario.getDataCriacao().isBefore(depois.plusSeconds(1)));
    }

    @Test
    @DisplayName("Deve validar todos os tipos de entrada")
    void shouldValidateAllTipoEntradaValues() {
        DiarioDeBordo.TipoEntrada[] tipos = DiarioDeBordo.TipoEntrada.values();
        
        for (DiarioDeBordo.TipoEntrada tipo : tipos) {
            diarioDeBordo.setTipoEntrada(tipo);
            assertEquals(tipo, diarioDeBordo.getTipoEntrada());
            assertNotNull(tipo.getDescricao());
            assertFalse(tipo.getDescricao().isEmpty());
        }
    }

    @Test
    @DisplayName("Deve aceitar coordenadas válidas do Brasil")
    void shouldAcceptValidBrazilianCoordinates() {
        // Coordenadas de várias cidades brasileiras
        
        // São Paulo
        diarioDeBordo.setLatitude(-23.5505);
        diarioDeBordo.setLongitude(-46.6333);
        assertEquals(-23.5505, diarioDeBordo.getLatitude());
        assertEquals(-46.6333, diarioDeBordo.getLongitude());

        // Manaus (extremo norte)
        diarioDeBordo.setLatitude(-3.1190);
        diarioDeBordo.setLongitude(-60.0217);
        assertEquals(-3.1190, diarioDeBordo.getLatitude());
        assertEquals(-60.0217, diarioDeBordo.getLongitude());

        // Porto Alegre (extremo sul)
        diarioDeBordo.setLatitude(-30.0346);
        diarioDeBordo.setLongitude(-51.2177);
        assertEquals(-30.0346, diarioDeBordo.getLatitude());
        assertEquals(-51.2177, diarioDeBordo.getLongitude());
    }

    @Test
    @DisplayName("Deve aceitar valores nulos para campos opcionais")
    void shouldAcceptNullValuesForOptionalFields() {
        diarioDeBordo.setQuilometragem(null);
        diarioDeBordo.setLatitude(null);
        diarioDeBordo.setLongitude(null);
        diarioDeBordo.setVelocidadeMedia(null);
        diarioDeBordo.setTempoViagemHoras(null);
        diarioDeBordo.setCondicaoClima(null);
        diarioDeBordo.setCondicaoEstrada(null);

        assertNull(diarioDeBordo.getQuilometragem());
        assertNull(diarioDeBordo.getLatitude());
        assertNull(diarioDeBordo.getLongitude());
        assertNull(diarioDeBordo.getVelocidadeMedia());
        assertNull(diarioDeBordo.getTempoViagemHoras());
        assertNull(diarioDeBordo.getCondicaoClima());
        assertNull(diarioDeBordo.getCondicaoEstrada());
    }

    @Test
    @DisplayName("Deve manter referência com viagem")
    void shouldMaintainReferenceWithViagem() {
        Viagem viagemTeste = new Viagem("Curitiba", "Joinville", 12.8, 5.92);
        viagemTeste.setId(55L);

        diarioDeBordo.setViagem(viagemTeste);
        
        assertEquals(viagemTeste, diarioDeBordo.getViagem());
        assertEquals(55L, diarioDeBordo.getViagem().getId());
    }

    @Test
    @DisplayName("Deve aceitar velocidades realistas")
    void shouldAcceptRealisticSpeeds() {
        // Velocidades típicas em diferentes cenários
        
        // Cidade (trânsito)
        diarioDeBordo.setVelocidadeMedia(25.0);
        assertEquals(25.0, diarioDeBordo.getVelocidadeMedia());

        // Estrada estadual
        diarioDeBordo.setVelocidadeMedia(70.0);
        assertEquals(70.0, diarioDeBordo.getVelocidadeMedia());

        // Rodovia
        diarioDeBordo.setVelocidadeMedia(90.0);
        assertEquals(90.0, diarioDeBordo.getVelocidadeMedia());

        // Velocidade muito baixa (congestionamento)
        diarioDeBordo.setVelocidadeMedia(5.5);
        assertEquals(5.5, diarioDeBordo.getVelocidadeMedia());
    }

    @Test
    @DisplayName("Deve aceitar tempos de viagem realistas")
    void shouldAcceptRealisticTravelTimes() {
        // Diferentes durações de viagem
        
        // Viagem curta (30 minutos)
        diarioDeBordo.setTempoViagemHoras(0.5);
        assertEquals(0.5, diarioDeBordo.getTempoViagemHoras());

        // Viagem média (3h45min)
        diarioDeBordo.setTempoViagemHoras(3.75);
        assertEquals(3.75, diarioDeBordo.getTempoViagemHoras());

        // Viagem longa (12 horas)
        diarioDeBordo.setTempoViagemHoras(12.0);
        assertEquals(12.0, diarioDeBordo.getTempoViagemHoras());
    }
}