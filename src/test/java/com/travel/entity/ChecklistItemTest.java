package com.travel.entity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ChecklistItem Entity Tests")
class ChecklistItemTest {

    private ChecklistItem checklistItem;
    private Viagem viagem;

    @BeforeEach
    void setUp() {
        checklistItem = new ChecklistItem();
        viagem = new Viagem();
        viagem.setId(1L);
    }

    @Test
    @DisplayName("Deve criar um item de checklist com construtor padrão")
    void shouldCreateChecklistItemWithDefaultConstructor() {
        assertNotNull(checklistItem);
        assertNotNull(checklistItem.getDataCriacao());
        assertEquals(false, checklistItem.getConcluido());
        assertEquals(ChecklistItem.PrioridadeItem.MEDIA, checklistItem.getPrioridade());
    }

    @Test
    @DisplayName("Deve criar um item de checklist com construtor parametrizado")
    void shouldCreateChecklistItemWithParameterizedConstructor() {
        String descricao = "CNH válida";
        ChecklistItem.CategoriaChecklist categoria = ChecklistItem.CategoriaChecklist.DOCUMENTOS;

        ChecklistItem itemParam = new ChecklistItem(descricao, categoria);

        assertEquals(descricao, itemParam.getDescricao());
        assertEquals(categoria, itemParam.getCategoria());
        assertNotNull(itemParam.getDataCriacao());
        assertEquals(false, itemParam.getConcluido());
    }

    @Test
    @DisplayName("Deve definir conclusão e atualizar data automaticamente")
    void shouldSetConclusaoAndUpdateDataAutomatically() {
        // Inicialmente não concluído
        assertFalse(checklistItem.getConcluido());
        assertNull(checklistItem.getDataConclusao());

        // Marcar como concluído
        checklistItem.setConcluido(true);

        assertTrue(checklistItem.getConcluido());
        assertNotNull(checklistItem.getDataConclusao());

        // Desmarcar - data de conclusão deve ser removida
        checklistItem.setConcluido(false);

        assertFalse(checklistItem.getConcluido());
        assertNull(checklistItem.getDataConclusao());
    }

    @Test
    @DisplayName("Deve manter data de conclusão quando já existe")
    void shouldKeepDataConclusaoWhenAlreadyExists() {
        LocalDateTime dataExistente = LocalDateTime.of(2024, 1, 15, 10, 30);
        checklistItem.setDataConclusao(dataExistente);
        checklistItem.setConcluido(true);

        // Se já tem data de conclusão, não deve alterar
        assertEquals(dataExistente, checklistItem.getDataConclusao());
    }

    @Test
    @DisplayName("Deve definir e obter viagem corretamente")
    void shouldSetAndGetViagemCorrectly() {
        checklistItem.setViagem(viagem);
        assertEquals(viagem, checklistItem.getViagem());
    }

    @Test
    @DisplayName("Deve definir e obter descrição corretamente")
    void shouldSetAndGetDescricaoCorrectly() {
        String descricao = "Verificar pressão dos pneus";
        checklistItem.setDescricao(descricao);
        assertEquals(descricao, checklistItem.getDescricao());
    }

    @Test
    @DisplayName("Deve definir e obter categoria corretamente")
    void shouldSetAndGetCategoriaCorrectly() {
        checklistItem.setCategoria(ChecklistItem.CategoriaChecklist.VEICULO);
        assertEquals(ChecklistItem.CategoriaChecklist.VEICULO, checklistItem.getCategoria());

        checklistItem.setCategoria(ChecklistItem.CategoriaChecklist.EMERGENCIA);
        assertEquals(ChecklistItem.CategoriaChecklist.EMERGENCIA, checklistItem.getCategoria());
    }

    @Test
    @DisplayName("Deve definir e obter prioridade corretamente")
    void shouldSetAndGetPrioridadeCorrectly() {
        checklistItem.setPrioridade(ChecklistItem.PrioridadeItem.ALTA);
        assertEquals(ChecklistItem.PrioridadeItem.ALTA, checklistItem.getPrioridade());

        checklistItem.setPrioridade(ChecklistItem.PrioridadeItem.CRITICA);
        assertEquals(ChecklistItem.PrioridadeItem.CRITICA, checklistItem.getPrioridade());
    }

    @Test
    @DisplayName("Deve definir e obter ordem do item corretamente")
    void shouldSetAndGetOrdemItemCorrectly() {
        Integer ordem = 5;
        checklistItem.setOrdemItem(ordem);
        assertEquals(ordem, checklistItem.getOrdemItem());
    }

    @Test
    @DisplayName("Deve definir e obter observações corretamente")
    void shouldSetAndGetObservacoesCorrectly() {
        String observacoes = "Verificar também o pneu reserva";
        checklistItem.setObservacoes(observacoes);
        assertEquals(observacoes, checklistItem.getObservacoes());
    }

    @Test
    @DisplayName("Deve testar enum CategoriaChecklist")
    void shouldTestCategoriaChecklistEnum() {
        assertEquals(7, ChecklistItem.CategoriaChecklist.values().length);
        
        assertEquals("Documentos", ChecklistItem.CategoriaChecklist.DOCUMENTOS.getDescricao());
        assertEquals("Veículo", ChecklistItem.CategoriaChecklist.VEICULO.getDescricao());
        assertEquals("Bagagem", ChecklistItem.CategoriaChecklist.BAGAGEM.getDescricao());
        assertEquals("Equipamentos", ChecklistItem.CategoriaChecklist.EQUIPAMENTOS.getDescricao());
        assertEquals("Emergência", ChecklistItem.CategoriaChecklist.EMERGENCIA.getDescricao());
        assertEquals("Financeiro", ChecklistItem.CategoriaChecklist.FINANCEIRO.getDescricao());
        assertEquals("Outros", ChecklistItem.CategoriaChecklist.OUTROS.getDescricao());
    }

    @Test
    @DisplayName("Deve testar enum PrioridadeItem")
    void shouldTestPrioridadeItemEnum() {
        assertEquals(4, ChecklistItem.PrioridadeItem.values().length);
        
        assertEquals("Baixa", ChecklistItem.PrioridadeItem.BAIXA.getDescricao());
        assertEquals("Média", ChecklistItem.PrioridadeItem.MEDIA.getDescricao());
        assertEquals("Alta", ChecklistItem.PrioridadeItem.ALTA.getDescricao());
        assertEquals("Crítica", ChecklistItem.PrioridadeItem.CRITICA.getDescricao());
    }

    @Test
    @DisplayName("Deve definir e obter datas corretamente")
    void shouldSetAndGetDatesCorrectly() {
        LocalDateTime dataCriacao = LocalDateTime.of(2024, 1, 10, 9, 0);
        LocalDateTime dataConclusao = LocalDateTime.of(2024, 1, 12, 16, 30);

        checklistItem.setDataCriacao(dataCriacao);
        checklistItem.setDataConclusao(dataConclusao);

        assertEquals(dataCriacao, checklistItem.getDataCriacao());
        assertEquals(dataConclusao, checklistItem.getDataConclusao());
    }

    @Test
    @DisplayName("Deve definir e obter ID corretamente")
    void shouldSetAndGetIdCorrectly() {
        Long id = 123L;
        checklistItem.setId(id);
        assertEquals(id, checklistItem.getId());
    }

    @Test
    @DisplayName("Deve validar todas as categorias")
    void shouldValidateAllCategorias() {
        ChecklistItem.CategoriaChecklist[] categorias = ChecklistItem.CategoriaChecklist.values();
        
        for (ChecklistItem.CategoriaChecklist categoria : categorias) {
            checklistItem.setCategoria(categoria);
            assertEquals(categoria, checklistItem.getCategoria());
            assertNotNull(categoria.getDescricao());
            assertFalse(categoria.getDescricao().isEmpty());
        }
    }

    @Test
    @DisplayName("Deve validar todas as prioridades")
    void shouldValidateAllPrioridades() {
        ChecklistItem.PrioridadeItem[] prioridades = ChecklistItem.PrioridadeItem.values();
        
        for (ChecklistItem.PrioridadeItem prioridade : prioridades) {
            checklistItem.setPrioridade(prioridade);
            assertEquals(prioridade, checklistItem.getPrioridade());
            assertNotNull(prioridade.getDescricao());
            assertFalse(prioridade.getDescricao().isEmpty());
        }
    }

    @Test
    @DisplayName("Deve permitir valores nulos para campos opcionais")
    void shouldAllowNullValuesForOptionalFields() {
        checklistItem.setObservacoes(null);
        checklistItem.setOrdemItem(null);

        assertNull(checklistItem.getObservacoes());
        assertNull(checklistItem.getOrdemItem());
    }

    @Test
    @DisplayName("Deve manter referência com viagem")
    void shouldMaintainReferenceWithViagem() {
        Viagem viagemTeste = new Viagem("Porto Alegre", "Florianópolis", 13.2, 5.75);
        viagemTeste.setId(88L);

        checklistItem.setViagem(viagemTeste);
        
        assertEquals(viagemTeste, checklistItem.getViagem());
        assertEquals(88L, checklistItem.getViagem().getId());
    }

    @Test
    @DisplayName("Deve processar múltiplas conclusões corretamente")
    void shouldProcessMultipleConclusionsCorrectly() {
        // Marcar como concluído
        checklistItem.setConcluido(true);
        LocalDateTime primeiraConclusao = checklistItem.getDataConclusao();
        
        assertTrue(checklistItem.getConcluido());
        assertNotNull(primeiraConclusao);

        // Tentar marcar novamente como concluído (não deve alterar data)
        checklistItem.setConcluido(true);
        
        assertTrue(checklistItem.getConcluido());
        assertEquals(primeiraConclusao, checklistItem.getDataConclusao());

        // Desmarcar
        checklistItem.setConcluido(false);
        
        assertFalse(checklistItem.getConcluido());
        assertNull(checklistItem.getDataConclusao());

        // Marcar novamente - deve criar nova data
        checklistItem.setConcluido(true);
        
        assertTrue(checklistItem.getConcluido());
        assertNotNull(checklistItem.getDataConclusao());
        // A nova data deve ser diferente (mais recente)
        assertTrue(checklistItem.getDataConclusao().isAfter(primeiraConclusao) || 
                  checklistItem.getDataConclusao().isEqual(primeiraConclusao));
    }
}