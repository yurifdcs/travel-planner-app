package com.travel.controller;

import com.travel.entity.Viagem;
import com.travel.entity.Parada;
import com.travel.entity.ChecklistItem;
import com.travel.entity.DiarioDeBordo;
import com.travel.entity.Abastecimento;
import com.travel.entity.Viagem.StatusViagem;
import com.travel.entity.Parada.TipoParada;
import com.travel.service.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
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

@WebMvcTest(WebController.class)
@DisplayName("WebController Unit Tests")
class WebControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ViagemService viagemService;

    @MockBean
    private ParadaService paradaService;

    @MockBean
    private ChecklistService checklistService;

    @MockBean
    private DiarioBordoService diarioBordoService;

    @MockBean
    private AbastecimentoService abastecimentoService;

    private Viagem viagemTeste;
    private List<Viagem> viagensList;

    @BeforeEach
    void setUp() {
        viagemTeste = new Viagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        viagemTeste.setId(1L);
        viagemTeste.setDistanciaKm(434.0);
        viagemTeste.setCustoEstimado(213.5);
        viagemTeste.setStatus(StatusViagem.PLANEJAMENTO);
        
        viagensList = Arrays.asList(viagemTeste);
    }

    @Test
    @DisplayName("GET / - Deve exibir dashboard com estatísticas")
    void shouldDisplayDashboardWithStatistics() throws Exception {
        // Given
        when(viagemService.listarTodas()).thenReturn(viagensList);
        when(viagemService.contarPorStatus(StatusViagem.PLANEJAMENTO)).thenReturn(5L);
        when(viagemService.contarPorStatus(StatusViagem.EM_ANDAMENTO)).thenReturn(2L);
        when(viagemService.contarPorStatus(StatusViagem.CONCLUIDA)).thenReturn(10L);
        when(viagemService.calcularCustoTotalViagensCompletas()).thenReturn(2500.75);

        // When & Then
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("viagens"))
                .andExpect(model().attributeExists("estatisticas"))
                .andExpect(model().attribute("viagens", hasSize(1)))
                .andExpect(model().attribute("estatisticas", hasEntry("totalPlanejamento", 5L)))
                .andExpect(model().attribute("estatisticas", hasEntry("totalEmAndamento", 2L)))
                .andExpect(model().attribute("estatisticas", hasEntry("totalConcluidas", 10L)))
                .andExpect(model().attribute("estatisticas", hasEntry("custoTotal", 2500.75)));

        verify(viagemService).listarTodas();
        verify(viagemService).contarPorStatus(StatusViagem.PLANEJAMENTO);
        verify(viagemService).contarPorStatus(StatusViagem.EM_ANDAMENTO);
        verify(viagemService).contarPorStatus(StatusViagem.CONCLUIDA);
        verify(viagemService).calcularCustoTotalViagensCompletas();
    }

    @Test
    @DisplayName("GET /mapa - Deve exibir página do mapa")
    void shouldDisplayMapPage() throws Exception {
        // Given
        when(viagemService.listarTodas()).thenReturn(viagensList);

        // When & Then
        mockMvc.perform(get("/mapa"))
                .andExpect(status().isOk())
                .andExpect(view().name("mapa"))
                .andExpect(model().attributeExists("viagens"))
                .andExpect(model().attribute("viagens", hasSize(1)));

        verify(viagemService).listarTodas();
    }

    @Test
    @DisplayName("GET /checklist - Deve exibir página do checklist")
    void shouldDisplayChecklistPage() throws Exception {
        // Given
        when(viagemService.listarTodas()).thenReturn(viagensList);

        // When & Then
        mockMvc.perform(get("/checklist"))
                .andExpect(status().isOk())
                .andExpect(view().name("checklist"))
                .andExpect(model().attributeExists("viagens"))
                .andExpect(model().attribute("viagens", hasSize(1)));

        verify(viagemService).listarTodas();
    }

    @Test
    @DisplayName("GET /diario - Deve exibir página do diário")
    void shouldDisplayDiaryPage() throws Exception {
        // Given
        when(viagemService.listarTodas()).thenReturn(viagensList);

        // When & Then
        mockMvc.perform(get("/diario"))
                .andExpect(status().isOk())
                .andExpect(view().name("diario"))
                .andExpect(model().attributeExists("viagens"));

        verify(viagemService).listarTodas();
    }

    @Test
    @DisplayName("GET /custos - Deve exibir página de custos")
    void shouldDisplayCostsPage() throws Exception {
        // Given
        when(viagemService.listarTodas()).thenReturn(viagensList);

        // When & Then
        mockMvc.perform(get("/custos"))
                .andExpect(status().isOk())
                .andExpect(view().name("custos"))
                .andExpect(model().attributeExists("viagens"));

        verify(viagemService).listarTodas();
    }

    @Test
    @DisplayName("GET /viagem/{id} - Deve exibir detalhes da viagem")
    void shouldDisplayTripDetails() throws Exception {
        // Given
        when(viagemService.buscarPorId(1L)).thenReturn(Optional.of(viagemTeste));

        // When & Then
        mockMvc.perform(get("/viagem/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("viagem-detalhes"))
                .andExpect(model().attributeExists("viagem"))
                .andExpect(model().attribute("viagem", is(viagemTeste)));

        verify(viagemService).buscarPorId(1L);
    }

    @Test
    @DisplayName("GET /viagem/{id} - Deve retornar 404 para viagem inexistente")
    void shouldReturn404ForNonExistentTrip() throws Exception {
        // Given
        when(viagemService.buscarPorId(999L)).thenReturn(Optional.empty());

        // When & Then
        mockMvc.perform(get("/viagem/999"))
                .andExpect(status().isNotFound())
                .andExpect(view().name("error/404"));

        verify(viagemService).buscarPorId(999L);
    }

    @Test
    @DisplayName("POST /viagem/criar - Deve criar nova viagem e redirecionar")
    void shouldCreateNewTripAndRedirect() throws Exception {
        // Given
        when(viagemService.criarViagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90))
                .thenReturn(viagemTeste);

        // When & Then
        mockMvc.perform(post("/viagem/criar")
                .param("origem", "São Paulo/SP")
                .param("destino", "Rio de Janeiro/RJ")
                .param("consumoMedio", "12.0")
                .param("precoCombustivel", "5.90"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/viagem/1"));

        verify(viagemService).criarViagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
    }

    @Test
    @DisplayName("GET /api/viagens-json - Deve retornar viagens em formato JSON para JavaScript")
    void shouldReturnTripsInJsonForJavaScript() throws Exception {
        // Given
        when(viagemService.listarTodas()).thenReturn(viagensList);

        // When & Then
        mockMvc.perform(get("/api/viagens-json"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].origem", is("São Paulo/SP")))
                .andExpect(jsonPath("$[0].destino", is("Rio de Janeiro/RJ")));

        verify(viagemService).listarTodas();
    }
}