package com.travel.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travel.entity.Viagem;
import com.travel.entity.Viagem.StatusViagem;
import com.travel.service.ViagemService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ViagemController.class)
@DisplayName("ViagemController Unit Tests")
class ViagemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ViagemService viagemService;

    @Autowired
    private ObjectMapper objectMapper;

    private Viagem viagemTeste;

    @BeforeEach
    void setUp() {
        viagemTeste = new Viagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        viagemTeste.setId(1L);
        viagemTeste.setDistanciaKm(434.0);
        viagemTeste.setCustoEstimado(213.5);
        viagemTeste.setDataCriacao(LocalDateTime.now());
        viagemTeste.setStatus(StatusViagem.PLANEJAMENTO);
    }

    @Test
    @DisplayName("GET /api/viagens - Deve listar todas as viagens")
    void shouldListAllViagens() throws Exception {
        // Given
        List<Viagem> viagens = Arrays.asList(viagemTeste);
        when(viagemService.listarTodas()).thenReturn(viagens);

        // When & Then
        mockMvc.perform(get("/api/viagens"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].origem", is("São Paulo/SP")))
                .andExpect(jsonPath("$[0].destino", is("Rio de Janeiro/RJ")))
                .andExpect(jsonPath("$[0].status", is("PLANEJAMENTO")));

        verify(viagemService).listarTodas();
    }

    @Test
    @DisplayName("GET /api/viagens/{id} - Deve buscar viagem por ID")
    void shouldFindViagemById() throws Exception {
        // Given
        when(viagemService.buscarPorId(1L)).thenReturn(Optional.of(viagemTeste));

        // When & Then
        mockMvc.perform(get("/api/viagens/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.origem", is("São Paulo/SP")))
                .andExpect(jsonPath("$.destino", is("Rio de Janeiro/RJ")))
                .andExpect(jsonPath("$.distanciaKm", is(434.0)))
                .andExpect(jsonPath("$.custoEstimado", is(213.5)));

        verify(viagemService).buscarPorId(1L);
    }

    @Test
    @DisplayName("GET /api/viagens/{id} - Deve retornar 404 quando viagem não existe")
    void shouldReturn404WhenViagemNotFound() throws Exception {
        // Given
        when(viagemService.buscarPorId(999L)).thenReturn(Optional.empty());

        // When & Then
        mockMvc.perform(get("/api/viagens/999"))
                .andExpect(status().isNotFound());

        verify(viagemService).buscarPorId(999L);
    }

    @Test
    @DisplayName("POST /api/viagens - Deve criar nova viagem")
    void shouldCreateNewViagem() throws Exception {
        // Given
        Viagem novaViagem = new Viagem("Brasília/DF", "Goiânia/GO", 11.0, 5.80);
        when(viagemService.salvar(any(Viagem.class))).thenReturn(novaViagem);

        // When & Then
        mockMvc.perform(post("/api/viagens")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(novaViagem)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.origem", is("Brasília/DF")))
                .andExpect(jsonPath("$.destino", is("Goiânia/GO")))
                .andExpect(jsonPath("$.consumoMedio", is(11.0)))
                .andExpect(jsonPath("$.precoCombustivel", is(5.80)));

        verify(viagemService).salvar(any(Viagem.class));
    }

    @Test
    @DisplayName("POST /api/viagens - Deve retornar 400 para dados inválidos")
    void shouldReturn400ForInvalidData() throws Exception {
        // Given - Viagem com dados inválidos
        Viagem viagemInvalida = new Viagem("", "", -10.0, -5.0);

        // When & Then
        mockMvc.perform(post("/api/viagens")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(viagemInvalida)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PUT /api/viagens/{id} - Deve atualizar viagem existente")
    void shouldUpdateExistingViagem() throws Exception {
        // Given
        viagemTeste.setDestino("Belo Horizonte/MG");
        when(viagemService.buscarPorId(1L)).thenReturn(Optional.of(viagemTeste));
        when(viagemService.salvar(any(Viagem.class))).thenReturn(viagemTeste);

        // When & Then
        mockMvc.perform(put("/api/viagens/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(viagemTeste)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.destino", is("Belo Horizonte/MG")));

        verify(viagemService).buscarPorId(1L);
        verify(viagemService).salvar(any(Viagem.class));
    }

    @Test
    @DisplayName("PUT /api/viagens/{id} - Deve retornar 404 ao atualizar viagem inexistente")
    void shouldReturn404WhenUpdatingNonExistentViagem() throws Exception {
        // Given
        when(viagemService.buscarPorId(999L)).thenReturn(Optional.empty());

        // When & Then
        mockMvc.perform(put("/api/viagens/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(viagemTeste)))
                .andExpect(status().isNotFound());

        verify(viagemService).buscarPorId(999L);
        verify(viagemService, never()).salvar(any());
    }

    @Test
    @DisplayName("DELETE /api/viagens/{id} - Deve excluir viagem")
    void shouldDeleteViagem() throws Exception {
        // Given
        when(viagemService.buscarPorId(1L)).thenReturn(Optional.of(viagemTeste));
        doNothing().when(viagemService).excluir(1L);

        // When & Then
        mockMvc.perform(delete("/api/viagens/1"))
                .andExpect(status().isNoContent());

        verify(viagemService).buscarPorId(1L);
        verify(viagemService).excluir(1L);
    }

    @Test
    @DisplayName("DELETE /api/viagens/{id} - Deve retornar 404 ao excluir viagem inexistente")
    void shouldReturn404WhenDeletingNonExistentViagem() throws Exception {
        // Given
        when(viagemService.buscarPorId(999L)).thenReturn(Optional.empty());

        // When & Then
        mockMvc.perform(delete("/api/viagens/999"))
                .andExpect(status().isNotFound());

        verify(viagemService).buscarPorId(999L);
        verify(viagemService, never()).excluir(any());
    }

    @Test
    @DisplayName("GET /api/viagens/status/{status} - Deve listar viagens por status")
    void shouldListViagensByStatus() throws Exception {
        // Given
        List<Viagem> viagens = Arrays.asList(viagemTeste);
        when(viagemService.listarPorStatus(StatusViagem.PLANEJAMENTO)).thenReturn(viagens);

        // When & Then
        mockMvc.perform(get("/api/viagens/status/PLANEJAMENTO"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].status", is("PLANEJAMENTO")));

        verify(viagemService).listarPorStatus(StatusViagem.PLANEJAMENTO);
    }

    @Test
    @DisplayName("POST /api/viagens/{id}/iniciar - Deve iniciar viagem")
    void shouldStartViagem() throws Exception {
        // Given
        viagemTeste.setStatus(StatusViagem.EM_ANDAMENTO);
        viagemTeste.setDataInicio(LocalDateTime.now());
        when(viagemService.iniciarViagem(1L)).thenReturn(viagemTeste);

        // When & Then
        mockMvc.perform(post("/api/viagens/1/iniciar"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status", is("EM_ANDAMENTO")))
                .andExpect(jsonPath("$.dataInicio", notNullValue()));

        verify(viagemService).iniciarViagem(1L);
    }

    @Test
    @DisplayName("POST /api/viagens/{id}/finalizar - Deve finalizar viagem")
    void shouldFinishViagem() throws Exception {
        // Given
        viagemTeste.setStatus(StatusViagem.CONCLUIDA);
        viagemTeste.setDataFim(LocalDateTime.now());
        when(viagemService.finalizarViagem(1L)).thenReturn(viagemTeste);

        // When & Then
        mockMvc.perform(post("/api/viagens/1/finalizar"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status", is("CONCLUIDA")))
                .andExpect(jsonPath("$.dataFim", notNullValue()));

        verify(viagemService).finalizarViagem(1L);
    }

    @Test
    @DisplayName("GET /api/viagens/buscar - Deve buscar viagens por origem e destino")
    void shouldSearchViagensByOrigemAndDestino() throws Exception {
        // Given
        List<Viagem> viagens = Arrays.asList(viagemTeste);
        when(viagemService.buscarPorOrigemEDestino("São Paulo", "Rio")).thenReturn(viagens);

        // When & Then
        mockMvc.perform(get("/api/viagens/buscar")
                .param("origem", "São Paulo")
                .param("destino", "Rio"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].origem", containsString("São Paulo")))
                .andExpect(jsonPath("$[0].destino", containsString("Rio")));

        verify(viagemService).buscarPorOrigemEDestino("São Paulo", "Rio");
    }

    @Test
    @DisplayName("GET /api/viagens/periodo - Deve buscar viagens por período")
    void shouldSearchViagensByPeriod() throws Exception {
        // Given
        LocalDateTime inicio = LocalDateTime.of(2024, 1, 1, 0, 0);
        LocalDateTime fim = LocalDateTime.of(2024, 1, 31, 23, 59);
        List<Viagem> viagens = Arrays.asList(viagemTeste);
        when(viagemService.buscarPorPeriodo(any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(viagens);

        // When & Then
        mockMvc.perform(get("/api/viagens/periodo")
                .param("inicio", "2024-01-01T00:00:00")
                .param("fim", "2024-01-31T23:59:59"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(1)));

        verify(viagemService).buscarPorPeriodo(any(LocalDateTime.class), any(LocalDateTime.class));
    }

    @Test
    @DisplayName("GET /api/viagens/estatisticas - Deve retornar estatísticas das viagens")
    void shouldReturnViagemStatistics() throws Exception {
        // Given
        when(viagemService.contarPorStatus(StatusViagem.PLANEJAMENTO)).thenReturn(5L);
        when(viagemService.contarPorStatus(StatusViagem.EM_ANDAMENTO)).thenReturn(2L);
        when(viagemService.contarPorStatus(StatusViagem.CONCLUIDA)).thenReturn(10L);
        when(viagemService.calcularCustoTotalViagensCompletas()).thenReturn(2500.75);
        when(viagemService.calcularMediaDistanciaViagens()).thenReturn(650.5);

        // When & Then
        mockMvc.perform(get("/api/viagens/estatisticas"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.totalPlanejamento", is(5)))
                .andExpect(jsonPath("$.totalEmAndamento", is(2)))
                .andExpect(jsonPath("$.totalConcluidas", is(10)))
                .andExpect(jsonPath("$.custoTotal", is(2500.75)))
                .andExpect(jsonPath("$.mediaDistancia", is(650.5)));

        verify(viagemService).contarPorStatus(StatusViagem.PLANEJAMENTO);
        verify(viagemService).contarPorStatus(StatusViagem.EM_ANDAMENTO);
        verify(viagemService).contarPorStatus(StatusViagem.CONCLUIDA);
        verify(viagemService).calcularCustoTotalViagensCompletas();
        verify(viagemService).calcularMediaDistanciaViagens();
    }

    @Test
    @DisplayName("POST /api/viagens/criar - Deve criar viagem com cálculo de rota")
    void shouldCreateViagemWithRouteCalculation() throws Exception {
        // Given
        when(viagemService.criarViagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90))
                .thenReturn(viagemTeste);

        // When & Then
        mockMvc.perform(post("/api/viagens/criar")
                .param("origem", "São Paulo/SP")
                .param("destino", "Rio de Janeiro/RJ")
                .param("consumoMedio", "12.0")
                .param("precoCombustivel", "5.90"))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.origem", is("São Paulo/SP")))
                .andExpect(jsonPath("$.destino", is("Rio de Janeiro/RJ")))
                .andExpect(jsonPath("$.distanciaKm", is(434.0)));

        verify(viagemService).criarViagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
    }

    @Test
    @DisplayName("PUT /api/viagens/{id}/custo - Deve atualizar custo estimado")
    void shouldUpdateEstimatedCost() throws Exception {
        // Given
        viagemTeste.setPrecoCombustivel(6.50);
        when(viagemService.atualizarCustoEstimado(1L, 6.50)).thenReturn(viagemTeste);

        // When & Then
        mockMvc.perform(put("/api/viagens/1/custo")
                .param("precoCombustivel", "6.50"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.precoCombustivel", is(6.50)));

        verify(viagemService).atualizarCustoEstimado(1L, 6.50);
    }

    @Test
    @DisplayName("Deve tratar exceções com ResponseEntity apropriado")
    void shouldHandleExceptionsWithProperResponseEntity() throws Exception {
        // Given
        when(viagemService.iniciarViagem(999L)).thenThrow(new RuntimeException("Viagem não encontrada"));

        // When & Then
        mockMvc.perform(post("/api/viagens/999/iniciar"))
                .andExpect(status().isNotFound());

        verify(viagemService).iniciarViagem(999L);
    }

    @Test
    @DisplayName("Deve validar parâmetros obrigatórios")
    void shouldValidateRequiredParameters() throws Exception {
        // When & Then - Parâmetros faltando na criação
        mockMvc.perform(post("/api/viagens/criar")
                .param("origem", "São Paulo/SP")
                // destino ausente
                .param("consumoMedio", "12.0")
                .param("precoCombustivel", "5.90"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve validar tipos de dados dos parâmetros")
    void shouldValidateParameterDataTypes() throws Exception {
        // When & Then - Tipo inválido
        mockMvc.perform(post("/api/viagens/criar")
                .param("origem", "São Paulo/SP")
                .param("destino", "Rio de Janeiro/RJ")
                .param("consumoMedio", "texto_invalido")
                .param("precoCombustivel", "5.90"))
                .andExpect(status().isBadRequest());
    }
}