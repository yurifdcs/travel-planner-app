package com.travel.entity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Parada Entity Tests")
class ParadaTest {

    private Parada parada;
    private Viagem viagem;

    @BeforeEach
    void setUp() {
        parada = new Parada();
        viagem = new Viagem();
        viagem.setId(1L);
    }

    @Test
    @DisplayName("Deve criar uma parada com construtor padrão")
    void shouldCreateParadaWithDefaultConstructor() {
        assertNotNull(parada);
        assertNull(parada.getId());
        assertNull(parada.getNome());
        assertNull(parada.getTipo());
    }

    @Test
    @DisplayName("Deve criar uma parada com construtor parametrizado")
    void shouldCreateParadaWithParameterizedConstructor() {
        String nome = "Posto Shell";
        Parada.TipoParada tipo = Parada.TipoParada.POSTO_COMBUSTIVEL;

        Parada paradaParametrizada = new Parada(nome, tipo);

        assertEquals(nome, paradaParametrizada.getNome());
        assertEquals(tipo, paradaParametrizada.getTipo());
    }

    @Test
    @DisplayName("Deve definir e obter viagem corretamente")
    void shouldSetAndGetViagemCorrectly() {
        parada.setViagem(viagem);
        assertEquals(viagem, parada.getViagem());
    }

    @Test
    @DisplayName("Deve definir e obter nome corretamente")
    void shouldSetAndGetNomeCorrectly() {
        String nome = "Hotel Fazenda Vista Alegre";
        parada.setNome(nome);
        assertEquals(nome, parada.getNome());
    }

    @Test
    @DisplayName("Deve definir e obter endereço corretamente")
    void shouldSetAndGetEnderecoCorrectly() {
        String endereco = "BR-101, km 250 - Salvador/BA";
        parada.setEndereco(endereco);
        assertEquals(endereco, parada.getEndereco());
    }

    @Test
    @DisplayName("Deve definir e obter coordenadas corretamente")
    void shouldSetAndGetCoordinatesCorrectly() {
        Double latitude = -12.9714;
        Double longitude = -38.5014;

        parada.setLatitude(latitude);
        parada.setLongitude(longitude);

        assertEquals(latitude, parada.getLatitude());
        assertEquals(longitude, parada.getLongitude());
    }

    @Test
    @DisplayName("Deve definir e obter tipo corretamente")
    void shouldSetAndGetTipoCorrectly() {
        parada.setTipo(Parada.TipoParada.HOTEL);
        assertEquals(Parada.TipoParada.HOTEL, parada.getTipo());

        parada.setTipo(Parada.TipoParada.RESTAURANTE);
        assertEquals(Parada.TipoParada.RESTAURANTE, parada.getTipo());
    }

    @Test
    @DisplayName("Deve definir e obter observações corretamente")
    void shouldSetAndGetObservacoesCorrectly() {
        String observacoes = "Posto com loja de conveniência e restaurante 24h";
        parada.setObservacoes(observacoes);
        assertEquals(observacoes, parada.getObservacoes());
    }

    @Test
    @DisplayName("Deve definir e obter ordem da parada corretamente")
    void shouldSetAndGetOrdemParadaCorrectly() {
        Integer ordem = 3;
        parada.setOrdemParada(ordem);
        assertEquals(ordem, parada.getOrdemParada());
    }

    @Test
    @DisplayName("Deve definir e obter datas corretamente")
    void shouldSetAndGetDatesCorrectly() {
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime planejada = agora.plusDays(2);
        LocalDateTime chegada = agora.plusDays(2).plusHours(10);
        LocalDateTime saida = agora.plusDays(2).plusHours(12);

        parada.setDataPlanejada(planejada);
        parada.setDataChegada(chegada);
        parada.setDataSaida(saida);

        assertEquals(planejada, parada.getDataPlanejada());
        assertEquals(chegada, parada.getDataChegada());
        assertEquals(saida, parada.getDataSaida());
    }

    @Test
    @DisplayName("Deve definir e obter tempo de permanência corretamente")
    void shouldSetAndGetTempoPermanenciaCorrectly() {
        Integer tempo = 90; // 1h30min
        parada.setTempoPermanenciaMinutos(tempo);
        assertEquals(tempo, parada.getTempoPermanenciaMinutos());
    }

    @Test
    @DisplayName("Deve definir e obter distância da origem corretamente")
    void shouldSetAndGetDistanciaOrigemCorrectly() {
        Double distancia = 350.75;
        parada.setDistanciaOrigemKm(distancia);
        assertEquals(distancia, parada.getDistanciaOrigemKm());
    }

    @Test
    @DisplayName("Deve definir e obter ID corretamente")
    void shouldSetAndGetIdCorrectly() {
        Long id = 456L;
        parada.setId(id);
        assertEquals(id, parada.getId());
    }

    @Test
    @DisplayName("Deve testar enum TipoParada")
    void shouldTestTipoParadaEnum() {
        assertEquals(6, Parada.TipoParada.values().length);
        
        assertEquals("Posto de Combustível", Parada.TipoParada.POSTO_COMBUSTIVEL.getDescricao());
        assertEquals("Hotel", Parada.TipoParada.HOTEL.getDescricao());
        assertEquals("Restaurante", Parada.TipoParada.RESTAURANTE.getDescricao());
        assertEquals("Atração Turística", Parada.TipoParada.ATRACAO_TURISTICA.getDescricao());
        assertEquals("Descanso", Parada.TipoParada.DESCANSO.getDescricao());
        assertEquals("Outros", Parada.TipoParada.OUTROS.getDescricao());
    }

    @Test
    @DisplayName("Deve validar todos os tipos de parada")
    void shouldValidateAllTipoParadaValues() {
        Parada.TipoParada[] tipos = Parada.TipoParada.values();
        
        for (Parada.TipoParada tipo : tipos) {
            parada.setTipo(tipo);
            assertEquals(tipo, parada.getTipo());
            assertNotNull(tipo.getDescricao());
            assertFalse(tipo.getDescricao().isEmpty());
        }
    }

    @Test
    @DisplayName("Deve aceitar coordenadas válidas")
    void shouldAcceptValidCoordinates() {
        // Coordenadas de São Paulo
        parada.setLatitude(-23.5505);
        parada.setLongitude(-46.6333);

        assertEquals(-23.5505, parada.getLatitude());
        assertEquals(-46.6333, parada.getLongitude());

        // Coordenadas de Fortaleza
        parada.setLatitude(-3.7172);
        parada.setLongitude(-38.5433);

        assertEquals(-3.7172, parada.getLatitude());
        assertEquals(-38.5433, parada.getLongitude());
    }

    @Test
    @DisplayName("Deve aceitar valores nulos para campos opcionais")
    void shouldAcceptNullValuesForOptionalFields() {
        parada.setLatitude(null);
        parada.setLongitude(null);
        parada.setObservacoes(null);
        parada.setTempoPermanenciaMinutos(null);
        parada.setDistanciaOrigemKm(null);

        assertNull(parada.getLatitude());
        assertNull(parada.getLongitude());
        assertNull(parada.getObservacoes());
        assertNull(parada.getTempoPermanenciaMinutos());
        assertNull(parada.getDistanciaOrigemKm());
    }

    @Test
    @DisplayName("Deve manter referência com viagem")
    void shouldMaintainReferenceWithViagem() {
        Viagem viagemTeste = new Viagem("São Paulo", "Rio de Janeiro", 12.0, 5.50);
        viagemTeste.setId(99L);

        parada.setViagem(viagemTeste);
        
        assertEquals(viagemTeste, parada.getViagem());
        assertEquals(99L, parada.getViagem().getId());
        assertEquals("São Paulo", parada.getViagem().getOrigem());
        assertEquals("Rio de Janeiro", parada.getViagem().getDestino());
    }
}