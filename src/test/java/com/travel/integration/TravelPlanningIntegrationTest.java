package com.travel.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travel.entity.Viagem;
import com.travel.entity.Parada;
import com.travel.entity.ChecklistItem;
import com.travel.entity.Viagem.StatusViagem;
import com.travel.entity.Parada.TipoParada;
import com.travel.entity.ChecklistItem.CategoriaItem;
import com.travel.repository.*;
import com.travel.service.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureWebMvc
@ActiveProfiles("test")
@Transactional
@DisplayName("Integration Tests - Complete Application Flow")
class TravelPlanningIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ViagemService viagemService;

    @Autowired
    private ParadaService paradaService;

    @Autowired
    private ChecklistService checklistService;

    @Autowired
    private ViagemRepository viagemRepository;

    @Autowired
    private ParadaRepository paradaRepository;

    @Autowired
    private ChecklistItemRepository checklistRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Viagem viagemTeste;

    @BeforeEach
    void setUp() {
        // Limpar dados antes de cada teste
        checklistRepository.deleteAll();
        paradaRepository.deleteAll();
        viagemRepository.deleteAll();
    }

    @Test
    @DisplayName("Fluxo completo: Criar viagem, adicionar paradas e checklist, executar viagem")
    void shouldExecuteCompleteTrip() throws Exception {
        // 1. Criar viagem
        viagemTeste = viagemService.criarViagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        assertNotNull(viagemTeste);
        assertEquals(StatusViagem.PLANEJAMENTO, viagemTeste.getStatus());

        // 2. Adicionar paradas
        Parada parada1 = paradaService.criarParada(viagemTeste.getId(), "Posto Shell - Volta Redonda", 
                                                   TipoParada.COMBUSTIVEL, "Abastecer e verificar pneus");
        Parada parada2 = paradaService.criarParada(viagemTeste.getId(), "Restaurante Sabor & Arte", 
                                                   TipoParada.ALIMENTACAO, "Almoço");

        assertNotNull(parada1);
        assertNotNull(parada2);
        assertEquals(1, parada1.getOrdem());
        assertEquals(2, parada2.getOrdem());

        // 3. Criar checklist padrão
        checklistService.criarChecklistPadrao(viagemTeste.getId());
        
        // Adicionar item personalizado
        ChecklistItem itemPersonalizado = checklistService.criarItem(viagemTeste.getId(), 
                                                                     "Levar máquina fotográfica", 
                                                                     CategoriaItem.BAGAGEM, false, "");

        // 4. Verificar dados através da API REST
        mockMvc.perform(get("/api/viagens/" + viagemTeste.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.origem", is("São Paulo/SP")))
                .andExpect(jsonPath("$.destino", is("Rio de Janeiro/RJ")))
                .andExpect(jsonPath("$.status", is("PLANEJAMENTO")));

        // 5. Verificar paradas
        var paradas = paradaService.listarPorViagem(viagemTeste.getId());
        assertEquals(2, paradas.size());

        // 6. Verificar checklist
        var itensChecklist = checklistService.listarPorViagem(viagemTeste.getId());
        assertTrue(itensChecklist.size() > 3); // Itens padrão + personalizado

        // 7. Marcar alguns itens do checklist como concluídos
        for (ChecklistItem item : itensChecklist) {
            if (item.isObrigatório()) {
                checklistService.marcarComoConcluido(item.getId());
            }
        }

        // 8. Verificar progresso do checklist
        Double progresso = checklistService.calcularProgresso(viagemTeste.getId());
        assertTrue(progresso > 0);

        // 9. Iniciar viagem
        Viagem viagemIniciada = viagemService.iniciarViagem(viagemTeste.getId());
        assertEquals(StatusViagem.EM_ANDAMENTO, viagemIniciada.getStatus());
        assertNotNull(viagemIniciada.getDataInicio());

        // 10. Marcar primeira parada como visitada
        paradaService.marcarComoVisitada(parada1.getId());
        var parada1Atualizada = paradaService.buscarPorId(parada1.getId()).get();
        assertTrue(parada1Atualizada.isVisitada());

        // 11. Verificar próxima parada
        var proximaParada = paradaService.buscarProximaParada(viagemTeste.getId());
        assertTrue(proximaParada.isPresent());
        assertEquals(parada2.getId(), proximaParada.get().getId());

        // 12. Finalizar viagem
        Viagem viagemFinalizada = viagemService.finalizarViagem(viagemTeste.getId());
        assertEquals(StatusViagem.CONCLUIDA, viagemFinalizada.getStatus());
        assertNotNull(viagemFinalizada.getDataFim());

        // 13. Verificar estatísticas finais
        assertEquals(1L, viagemService.contarPorStatus(StatusViagem.CONCLUIDA));
        assertEquals(0L, viagemService.contarPorStatus(StatusViagem.EM_ANDAMENTO));
    }

    @Test
    @DisplayName("Fluxo de erro: Tentar operações em viagem inexistente")
    void shouldHandleErrorsForNonExistentTrip() {
        // Tentar iniciar viagem inexistente
        assertThrows(RuntimeException.class, () -> {
            viagemService.iniciarViagem(999L);
        });

        // Tentar adicionar parada em viagem inexistente
        assertThrows(RuntimeException.class, () -> {
            paradaService.criarParada(999L, "Local", TipoParada.DESCANSO, "");
        });

        // Tentar criar checklist em viagem inexistente
        assertThrows(RuntimeException.class, () -> {
            checklistService.criarChecklistPadrao(999L);
        });
    }

    @Test
    @DisplayName("Teste de performance: Criar múltiplas viagens e verificar consultas")
    void shouldHandleMultipleTripsPerformance() {
        // Criar múltiplas viagens
        for (int i = 1; i <= 10; i++) {
            viagemService.criarViagem("Origem " + i, "Destino " + i, 12.0, 5.90);
        }

        // Verificar contagem
        var todasViagens = viagemService.listarTodas();
        assertEquals(10, todasViagens.size());

        // Verificar estatísticas
        assertEquals(10L, viagemService.contarPorStatus(StatusViagem.PLANEJAMENTO));
        assertEquals(0L, viagemService.contarPorStatus(StatusViagem.EM_ANDAMENTO));
        assertEquals(0L, viagemService.contarPorStatus(StatusViagem.CONCLUIDA));

        // Iniciar algumas viagens
        for (int i = 0; i < 3; i++) {
            viagemService.iniciarViagem(todasViagens.get(i).getId());
        }

        // Finalizar uma viagem
        viagemService.finalizarViagem(todasViagens.get(0).getId());

        // Verificar estatísticas finais
        assertEquals(7L, viagemService.contarPorStatus(StatusViagem.PLANEJAMENTO));
        assertEquals(2L, viagemService.contarPorStatus(StatusViagem.EM_ANDAMENTO));
        assertEquals(1L, viagemService.contarPorStatus(StatusViagem.CONCLUIDA));
    }

    @Test
    @DisplayName("Teste de integridade: Excluir viagem deve excluir dados relacionados")
    void shouldMaintainDataIntegrityWhenDeletingTrip() {
        // Criar viagem completa
        viagemTeste = viagemService.criarViagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        
        // Adicionar dados relacionados
        paradaService.criarParada(viagemTeste.getId(), "Parada Teste", TipoParada.DESCANSO, "");
        checklistService.criarItem(viagemTeste.getId(), "Item Teste", CategoriaItem.OUTROS, false, "");

        // Verificar que os dados existem
        assertEquals(1, paradaService.listarPorViagem(viagemTeste.getId()).size());
        assertEquals(1, checklistService.listarPorViagem(viagemTeste.getId()).size());

        // Excluir viagem
        viagemService.excluir(viagemTeste.getId());

        // Verificar que a viagem foi excluída
        assertTrue(viagemService.buscarPorId(viagemTeste.getId()).isEmpty());

        // Verificar integridade referencial (dados relacionados também devem ser excluídos)
        assertEquals(0, paradaService.listarPorViagem(viagemTeste.getId()).size());
        assertEquals(0, checklistService.listarPorViagem(viagemTeste.getId()).size());
    }

    @Test
    @DisplayName("Teste de busca e filtros: Verificar funcionalidades de pesquisa")
    void shouldTestSearchAndFilterFunctionalities() {
        // Criar viagens com diferentes características
        Viagem viagem1 = viagemService.criarViagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        Viagem viagem2 = viagemService.criarViagem("São Paulo/SP", "Belo Horizonte/MG", 13.0, 6.00);
        Viagem viagem3 = viagemService.criarViagem("Rio de Janeiro/RJ", "Salvador/BA", 11.0, 5.80);

        // Iniciar uma viagem
        viagemService.iniciarViagem(viagem1.getId());

        // Finalizar uma viagem
        viagemService.finalizarViagem(viagem1.getId());

        // Buscar por origem e destino
        var viagensSP = viagemService.buscarPorOrigemEDestino("São Paulo", "");
        assertEquals(2, viagensSP.size());

        var viagensRio = viagemService.buscarPorOrigemEDestino("", "Rio");
        assertEquals(1, viagensRio.size());

        // Filtrar por status
        var viagensPlanejamento = viagemService.listarPorStatus(StatusViagem.PLANEJAMENTO);
        assertEquals(2, viagensPlanejamento.size());

        var viagensConcluidas = viagemService.listarPorStatus(StatusViagem.CONCLUIDA);
        assertEquals(1, viagensConcluidas.size());

        // Verificar estatísticas
        assertEquals(2L, viagemService.contarPorStatus(StatusViagem.PLANEJAMENTO));
        assertEquals(0L, viagemService.contarPorStatus(StatusViagem.EM_ANDAMENTO));
        assertEquals(1L, viagemService.contarPorStatus(StatusViagem.CONCLUIDA));
    }

    @Test
    @DisplayName("Teste de validação: Verificar regras de negócio")
    void shouldValidateBusinessRules() {
        // Criar viagem
        viagemTeste = viagemService.criarViagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);

        // Tentar iniciar viagem já iniciada (deve funcionar sem erro)
        viagemService.iniciarViagem(viagemTeste.getId());
        
        // Verificar que a viagem foi iniciada
        var viagemIniciada = viagemService.buscarPorId(viagemTeste.getId()).get();
        assertEquals(StatusViagem.EM_ANDAMENTO, viagemIniciada.getStatus());

        // Finalizar viagem
        viagemService.finalizarViagem(viagemTeste.getId());
        
        // Verificar que a viagem foi finalizada
        var viagemFinalizada = viagemService.buscarPorId(viagemTeste.getId()).get();
        assertEquals(StatusViagem.CONCLUIDA, viagemFinalizada.getStatus());

        // Verificar checklist
        checklistService.criarChecklistPadrao(viagemTeste.getId());
        var itens = checklistService.listarPorViagem(viagemTeste.getId());
        assertTrue(itens.size() > 0);

        // Marcar itens obrigatórios como concluídos
        for (ChecklistItem item : itens) {
            if (item.isObrigatório()) {
                checklistService.marcarComoConcluido(item.getId());
            }
        }

        // Verificar se itens obrigatórios estão completos
        boolean obrigatoriosCompletos = checklistService.isItensObrigatoriosCompletos(viagemTeste.getId());
        assertTrue(obrigatoriosCompletos);
    }
}