package com.travel.entity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Abastecimento Entity Tests")
class AbastecimentoTest {

    private Abastecimento abastecimento;
    private Viagem viagem;

    @BeforeEach
    void setUp() {
        abastecimento = new Abastecimento();
        viagem = new Viagem();
        viagem.setId(1L);
    }

    @Test
    @DisplayName("Deve criar um abastecimento com construtor padrão")
    void shouldCreateAbastecimentoWithDefaultConstructor() {
        assertNotNull(abastecimento);
        assertNotNull(abastecimento.getDataAbastecimento());
        assertEquals(Abastecimento.TipoCombustivel.GASOLINA, abastecimento.getTipoCombustivel());
    }

    @Test
    @DisplayName("Deve criar um abastecimento com construtor parametrizado")
    void shouldCreateAbastecimentoWithParameterizedConstructor() {
        Double litros = 45.5;
        Double valorTotal = 270.75;
        String local = "Posto Shell - BR-101";

        Abastecimento abastecimentoParam = new Abastecimento(litros, valorTotal, local);

        assertEquals(litros, abastecimentoParam.getLitros());
        assertEquals(valorTotal, abastecimentoParam.getValorTotal());
        assertEquals(local, abastecimentoParam.getLocal());
        assertNotNull(abastecimentoParam.getDataAbastecimento());
        
        // Deve calcular preço por litro automaticamente
        assertEquals(5.95, abastecimentoParam.getPrecoPorLitro(), 0.01);
    }

    @Test
    @DisplayName("Deve calcular preço por litro automaticamente")
    void shouldCalculatePrecoPorLitroAutomatically() {
        abastecimento.setLitros(50.0);
        abastecimento.setValorTotal(295.0);

        // O setter deve calcular automaticamente
        assertEquals(5.90, abastecimento.getPrecoPorLitro(), 0.01);
    }

    @Test
    @DisplayName("Deve calcular distância percorrida automaticamente")
    void shouldCalculateDistanciaPercorridaAutomatically() {
        abastecimento.setQuilometragemAnterior(100000.0);
        abastecimento.setQuilometragemAtual(100350.0);

        assertEquals(350.0, abastecimento.getDistanciaPercorrida());
    }

    @Test
    @DisplayName("Deve calcular consumo real automaticamente")
    void shouldCalculateConsumoRealAutomatically() {
        abastecimento.setQuilometragemAnterior(100000.0);
        abastecimento.setQuilometragemAtual(100400.0); // 400 km percorridos
        abastecimento.setLitros(32.0); // 32 litros

        // Consumo = 400 km / 32 litros = 12.5 km/l
        assertEquals(12.5, abastecimento.getConsumoReal(), 0.01);
    }

    @Test
    @DisplayName("Deve definir e obter viagem corretamente")
    void shouldSetAndGetViagemCorrectly() {
        abastecimento.setViagem(viagem);
        assertEquals(viagem, abastecimento.getViagem());
    }

    @Test
    @DisplayName("Deve definir e obter data do abastecimento corretamente")
    void shouldSetAndGetDataAbastecimentoCorrectly() {
        LocalDateTime data = LocalDateTime.of(2024, 1, 15, 14, 30);
        abastecimento.setDataAbastecimento(data);
        assertEquals(data, abastecimento.getDataAbastecimento());
    }

    @Test
    @DisplayName("Deve definir e obter litros corretamente")
    void shouldSetAndGetLitrosCorrectly() {
        Double litros = 42.8;
        abastecimento.setLitros(litros);
        assertEquals(litros, abastecimento.getLitros());
    }

    @Test
    @DisplayName("Deve definir e obter valor total corretamente")
    void shouldSetAndGetValorTotalCorrectly() {
        Double valor = 253.64;
        abastecimento.setValorTotal(valor);
        assertEquals(valor, abastecimento.getValorTotal());
    }

    @Test
    @DisplayName("Deve definir e obter local corretamente")
    void shouldSetAndGetLocalCorrectly() {
        String local = "Auto Posto Bandeira - Via Dutra, km 180";
        abastecimento.setLocal(local);
        assertEquals(local, abastecimento.getLocal());
    }

    @Test
    @DisplayName("Deve definir e obter observações corretamente")
    void shouldSetAndGetObservacoesCorrectly() {
        String observacoes = "Posto com boa estrutura, loja de conveniência e restaurante";
        abastecimento.setObservacoes(observacoes);
        assertEquals(observacoes, abastecimento.getObservacoes());
    }

    @Test
    @DisplayName("Deve definir e obter tipo de combustível corretamente")
    void shouldSetAndGetTipoCombustivelCorrectly() {
        abastecimento.setTipoCombustivel(Abastecimento.TipoCombustivel.ETANOL);
        assertEquals(Abastecimento.TipoCombustivel.ETANOL, abastecimento.getTipoCombustivel());

        abastecimento.setTipoCombustivel(Abastecimento.TipoCombustivel.DIESEL);
        assertEquals(Abastecimento.TipoCombustivel.DIESEL, abastecimento.getTipoCombustivel());
    }

    @Test
    @DisplayName("Deve testar enum TipoCombustivel")
    void shouldTestTipoCombustivelEnum() {
        assertEquals(4, Abastecimento.TipoCombustivel.values().length);
        
        assertEquals("Gasolina", Abastecimento.TipoCombustivel.GASOLINA.getDescricao());
        assertEquals("Etanol", Abastecimento.TipoCombustivel.ETANOL.getDescricao());
        assertEquals("Diesel", Abastecimento.TipoCombustivel.DIESEL.getDescricao());
        assertEquals("GNV", Abastecimento.TipoCombustivel.GNV.getDescricao());
    }

    @Test
    @DisplayName("Não deve calcular preço por litro com litros zero")
    void shouldNotCalculatePrecoPorLitroWithZeroLitros() {
        abastecimento.setLitros(0.0);
        abastecimento.setValorTotal(100.0);

        assertNull(abastecimento.getPrecoPorLitro());
    }

    @Test
    @DisplayName("Não deve calcular preço por litro com valores nulos")
    void shouldNotCalculatePrecoPorLitroWithNullValues() {
        abastecimento.setLitros(null);
        abastecimento.setValorTotal(100.0);

        assertNull(abastecimento.getPrecoPorLitro());

        abastecimento.setLitros(50.0);
        abastecimento.setValorTotal(null);

        assertNull(abastecimento.getPrecoPorLitro());
    }

    @Test
    @DisplayName("Não deve calcular consumo real com litros zero")
    void shouldNotCalculateConsumoRealWithZeroLitros() {
        abastecimento.setQuilometragemAnterior(100000.0);
        abastecimento.setQuilometragemAtual(100400.0);
        abastecimento.setLitros(0.0);

        assertNull(abastecimento.getConsumoReal());
    }

    @Test
    @DisplayName("Deve aceitar quilometragem válida")
    void shouldAcceptValidQuilometragem() {
        Double kmAnterior = 98750.5;
        Double kmAtual = 99123.8;

        abastecimento.setQuilometragemAnterior(kmAnterior);
        abastecimento.setQuilometragemAtual(kmAtual);

        assertEquals(kmAnterior, abastecimento.getQuilometragemAnterior());
        assertEquals(kmAtual, abastecimento.getQuilometragemAtual());
        assertEquals(373.3, abastecimento.getDistanciaPercorrida(), 0.01);
    }

    @Test
    @DisplayName("Deve calcular consumo com valores decimais precisos")
    void shouldCalculateConsumoWithPreciseDecimals() {
        abastecimento.setQuilometragemAnterior(50000.0);
        abastecimento.setQuilometragemAtual(50487.6); // 487.6 km
        abastecimento.setLitros(39.8); // 39.8 litros

        // Consumo = 487.6 / 39.8 = 12.251... km/l
        assertEquals(12.251, abastecimento.getConsumoReal(), 0.01);
    }

    @Test
    @DisplayName("Deve manter referência com viagem")
    void shouldMaintainReferenceWithViagem() {
        Viagem viagemTeste = new Viagem("Belo Horizonte", "Salvador", 11.5, 6.20);
        viagemTeste.setId(77L);

        abastecimento.setViagem(viagemTeste);
        
        assertEquals(viagemTeste, abastecimento.getViagem());
        assertEquals(77L, abastecimento.getViagem().getId());
    }

    @Test
    @DisplayName("Deve definir e obter ID corretamente")
    void shouldSetAndGetIdCorrectly() {
        Long id = 789L;
        abastecimento.setId(id);
        assertEquals(id, abastecimento.getId());
    }

    @Test
    @DisplayName("Deve validar todos os tipos de combustível")
    void shouldValidateAllTipoCombustivelValues() {
        Abastecimento.TipoCombustivel[] tipos = Abastecimento.TipoCombustivel.values();
        
        for (Abastecimento.TipoCombustivel tipo : tipos) {
            abastecimento.setTipoCombustivel(tipo);
            assertEquals(tipo, abastecimento.getTipoCombustivel());
            assertNotNull(tipo.getDescricao());
            assertFalse(tipo.getDescricao().isEmpty());
        }
    }
}