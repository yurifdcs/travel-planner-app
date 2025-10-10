package com.travel.service;

import com.travel.entity.ChecklistItem;
import com.travel.entity.Viagem;
import com.travel.entity.ChecklistItem.CategoriaItem;
import com.travel.repository.ChecklistItemRepository;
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
@DisplayName("ChecklistService Unit Tests")
class ChecklistServiceTest {

    @Mock
    private ChecklistItemRepository checklistRepository;

    @Mock
    private ViagemService viagemService;

    @InjectMocks
    private ChecklistService checklistService;

    private Viagem viagem;
    private ChecklistItem item;

    @BeforeEach
    void setUp() {
        viagem = new Viagem("São Paulo/SP", "Rio de Janeiro/RJ", 12.0, 5.90);
        viagem.setId(1L);

        item = new ChecklistItem();
        item.setId(1L);
        item.setViagem(viagem);
        item.setDescricao("Verificar pneus");
        item.setCategoria(CategoriaItem.VEICULO);
        item.setObrigatório(true);
        item.setConcluido(false);
    }

    @Test
    @DisplayName("Deve listar todos os itens do checklist")
    void shouldListAllChecklistItems() {
        // Given
        List<ChecklistItem> itensEsperados = Arrays.asList(item);
        when(checklistRepository.findAll()).thenReturn(itensEsperados);

        // When
        List<ChecklistItem> itens = checklistService.listarTodos();

        // Then
        assertEquals(1, itens.size());
        assertEquals(item, itens.get(0));
        verify(checklistRepository).findAll();
    }

    @Test
    @DisplayName("Deve buscar item por ID")
    void shouldFindItemById() {
        // Given
        when(checklistRepository.findById(1L)).thenReturn(Optional.of(item));

        // When
        Optional<ChecklistItem> resultado = checklistService.buscarPorId(1L);

        // Then
        assertTrue(resultado.isPresent());
        assertEquals(item, resultado.get());
        verify(checklistRepository).findById(1L);
    }

    @Test
    @DisplayName("Deve retornar Optional vazio quando item não existe")
    void shouldReturnEmptyOptionalWhenItemNotExists() {
        // Given
        when(checklistRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        Optional<ChecklistItem> resultado = checklistService.buscarPorId(999L);

        // Then
        assertFalse(resultado.isPresent());
        verify(checklistRepository).findById(999L);
    }

    @Test
    @DisplayName("Deve listar itens por viagem")
    void shouldListItemsByViagem() {
        // Given
        List<ChecklistItem> itensEsperados = Arrays.asList(item);
        when(checklistRepository.findByViagemIdOrderByObrigatorioDescCategoriaAsc(1L)).thenReturn(itensEsperados);

        // When
        List<ChecklistItem> itens = checklistService.listarPorViagem(1L);

        // Then
        assertEquals(1, itens.size());
        assertEquals(item, itens.get(0));
        verify(checklistRepository).findByViagemIdOrderByObrigatorioDescCategoriaAsc(1L);
    }

    @Test
    @DisplayName("Deve listar itens por categoria")
    void shouldListItemsByCategoria() {
        // Given
        List<ChecklistItem> itensEsperados = Arrays.asList(item);
        when(checklistRepository.findByViagemIdAndCategoriaOrderByObrigatorioDesc(1L, CategoriaItem.VEICULO))
                .thenReturn(itensEsperados);

        // When
        List<ChecklistItem> itens = checklistService.listarPorCategoria(1L, CategoriaItem.VEICULO);

        // Then
        assertEquals(1, itens.size());
        assertEquals(item, itens.get(0));
        verify(checklistRepository).findByViagemIdAndCategoriaOrderByObrigatorioDesc(1L, CategoriaItem.VEICULO);
    }

    @Test
    @DisplayName("Deve salvar novo item")
    void shouldSaveNewItem() {
        // Given
        ChecklistItem novoItem = new ChecklistItem();
        novoItem.setDescricao("Abastecer tanque");
        novoItem.setCategoria(CategoriaItem.VEICULO);
        novoItem.setObrigatório(true);

        when(checklistRepository.save(any(ChecklistItem.class))).thenReturn(novoItem);

        // When
        ChecklistItem itemSalvo = checklistService.salvar(novoItem);

        // Then
        assertNotNull(itemSalvo);
        assertEquals("Abastecer tanque", itemSalvo.getDescricao());
        assertEquals(CategoriaItem.VEICULO, itemSalvo.getCategoria());
        assertTrue(itemSalvo.isObrigatório());
        verify(checklistRepository).save(novoItem);
    }

    @Test
    @DisplayName("Deve criar item de checklist")
    void shouldCreateChecklistItem() {
        // Given
        when(viagemService.buscarPorId(1L)).thenReturn(Optional.of(viagem));
        when(checklistRepository.save(any(ChecklistItem.class))).thenAnswer(invocation -> {
            ChecklistItem i = invocation.getArgument(0);
            i.setId(2L);
            return i;
        });

        // When
        ChecklistItem itemCriado = checklistService.criarItem(1L, "Documentação do veículo", 
                                                              CategoriaItem.DOCUMENTOS, true, "RG, CNH, CRLV");

        // Then
        assertNotNull(itemCriado);
        assertEquals("Documentação do veículo", itemCriado.getDescricao());
        assertEquals(CategoriaItem.DOCUMENTOS, itemCriado.getCategoria());
        assertTrue(itemCriado.isObrigatório());
        assertEquals("RG, CNH, CRLV", itemCriado.getObservacoes());
        assertEquals(viagem, itemCriado.getViagem());
        assertFalse(itemCriado.isConcluido()); // Novo item não concluído
        
        verify(viagemService).buscarPorId(1L);
        verify(checklistRepository).save(any(ChecklistItem.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar item com viagem inexistente")
    void shouldThrowExceptionWhenCreatingItemWithNonExistentViagem() {
        // Given
        when(viagemService.buscarPorId(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            checklistService.criarItem(999L, "Item teste", CategoriaItem.OUTROS, false, "");
        });

        assertEquals("Viagem não encontrada", exception.getMessage());
        verify(viagemService).buscarPorId(999L);
        verify(checklistRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve excluir item")
    void shouldDeleteItem() {
        // When
        checklistService.excluir(1L);

        // Then
        verify(checklistRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Deve marcar item como concluído")
    void shouldMarkItemAsCompleted() {
        // Given
        when(checklistRepository.findById(1L)).thenReturn(Optional.of(item));
        when(checklistRepository.save(any(ChecklistItem.class))).thenReturn(item);

        // When
        ChecklistItem itemConcluido = checklistService.marcarComoConcluido(1L);

        // Then
        assertTrue(itemConcluido.isConcluido());
        assertNotNull(itemConcluido.getDataConclusao());
        
        verify(checklistRepository).findById(1L);
        verify(checklistRepository).save(item);
    }

    @Test
    @DisplayName("Deve lançar exceção ao marcar item inexistente como concluído")
    void shouldThrowExceptionWhenMarkingNonExistentItemAsCompleted() {
        // Given
        when(checklistRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            checklistService.marcarComoConcluido(999L);
        });

        assertEquals("Item não encontrado", exception.getMessage());
        verify(checklistRepository).findById(999L);
        verify(checklistRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve desmarcar item como concluído")
    void shouldUnmarkItemAsCompleted() {
        // Given
        item.setConcluido(true);
        item.setDataConclusao(LocalDateTime.now());
        when(checklistRepository.findById(1L)).thenReturn(Optional.of(item));
        when(checklistRepository.save(any(ChecklistItem.class))).thenReturn(item);

        // When
        ChecklistItem itemDesmarcado = checklistService.desmarcarConcluido(1L);

        // Then
        assertFalse(itemDesmarcado.isConcluido());
        assertNull(itemDesmarcado.getDataConclusao());
        
        verify(checklistRepository).findById(1L);
        verify(checklistRepository).save(item);
    }

    @Test
    @DisplayName("Deve listar itens pendentes")
    void shouldListPendingItems() {
        // Given
        List<ChecklistItem> itensPendentes = Arrays.asList(item);
        when(checklistRepository.findByViagemIdAndConcluidoFalseOrderByObrigatorioDesc(1L))
                .thenReturn(itensPendentes);

        // When
        List<ChecklistItem> itens = checklistService.listarItensPendentes(1L);

        // Then
        assertEquals(1, itens.size());
        assertFalse(itens.get(0).isConcluido());
        verify(checklistRepository).findByViagemIdAndConcluidoFalseOrderByObrigatorioDesc(1L);
    }

    @Test
    @DisplayName("Deve listar itens concluídos")
    void shouldListCompletedItems() {
        // Given
        item.setConcluido(true);
        List<ChecklistItem> itensConcluidos = Arrays.asList(item);
        when(checklistRepository.findByViagemIdAndConcluidoTrueOrderByDataConclusaoDesc(1L))
                .thenReturn(itensConcluidos);

        // When
        List<ChecklistItem> itens = checklistService.listarItensConcluidos(1L);

        // Then
        assertEquals(1, itens.size());
        assertTrue(itens.get(0).isConcluido());
        verify(checklistRepository).findByViagemIdAndConcluidoTrueOrderByDataConclusaoDesc(1L);
    }

    @Test
    @DisplayName("Deve listar itens obrigatórios pendentes")
    void shouldListPendingMandatoryItems() {
        // Given
        List<ChecklistItem> itensObrigatorios = Arrays.asList(item);
        when(checklistRepository.findByViagemIdAndObrigatorioTrueAndConcluidoFalse(1L))
                .thenReturn(itensObrigatorios);

        // When
        List<ChecklistItem> itens = checklistService.listarItensObrigatoriosPendentes(1L);

        // Then
        assertEquals(1, itens.size());
        assertTrue(itens.get(0).isObrigatório());
        assertFalse(itens.get(0).isConcluido());
        verify(checklistRepository).findByViagemIdAndObrigatorioTrueAndConcluidoFalse(1L);
    }

    @Test
    @DisplayName("Deve calcular progresso do checklist")
    void shouldCalculateChecklistProgress() {
        // Given
        when(checklistRepository.countByViagemId(1L)).thenReturn(10L);
        when(checklistRepository.countByViagemIdAndConcluidoTrue(1L)).thenReturn(6L);

        // When
        Double progresso = checklistService.calcularProgresso(1L);

        // Then
        assertEquals(60.0, progresso); // 6/10 * 100 = 60%
        verify(checklistRepository).countByViagemId(1L);
        verify(checklistRepository).countByViagemIdAndConcluidoTrue(1L);
    }

    @Test
    @DisplayName("Deve retornar 0% quando não há itens no checklist")
    void shouldReturnZeroProgressWhenNoItems() {
        // Given
        when(checklistRepository.countByViagemId(1L)).thenReturn(0L);

        // When
        Double progresso = checklistService.calcularProgresso(1L);

        // Then
        assertEquals(0.0, progresso);
        verify(checklistRepository).countByViagemId(1L);
        verify(checklistRepository, never()).countByViagemIdAndConcluidoTrue(any());
    }

    @Test
    @DisplayName("Deve verificar se checklist está completo")
    void shouldCheckIfChecklistIsComplete() {
        // Given
        when(checklistRepository.countByViagemIdAndConcluidoFalse(1L)).thenReturn(0L);

        // When
        boolean completo = checklistService.isChecklistCompleto(1L);

        // Then
        assertTrue(completo);
        verify(checklistRepository).countByViagemIdAndConcluidoFalse(1L);
    }

    @Test
    @DisplayName("Deve verificar se itens obrigatórios estão completos")
    void shouldCheckIfMandatoryItemsAreComplete() {
        // Given
        when(checklistRepository.countByViagemIdAndObrigatorioTrueAndConcluidoFalse(1L)).thenReturn(0L);

        // When
        boolean completo = checklistService.isItensObrigatoriosCompletos(1L);

        // Then
        assertTrue(completo);
        verify(checklistRepository).countByViagemIdAndObrigatorioTrueAndConcluidoFalse(1L);
    }

    @Test
    @DisplayName("Deve contar itens por categoria")
    void shouldCountItemsByCategory() {
        // Given
        when(checklistRepository.countByViagemIdAndCategoria(1L, CategoriaItem.VEICULO)).thenReturn(5L);

        // When
        long count = checklistService.contarPorCategoria(1L, CategoriaItem.VEICULO);

        // Then
        assertEquals(5L, count);
        verify(checklistRepository).countByViagemIdAndCategoria(1L, CategoriaItem.VEICULO);
    }

    @Test
    @DisplayName("Deve criar checklist padrão para viagem")
    void shouldCreateDefaultChecklistForTrip() {
        // Given
        when(viagemService.buscarPorId(1L)).thenReturn(Optional.of(viagem));
        when(checklistRepository.saveAll(anyList())).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        List<ChecklistItem> itensDefault = checklistService.criarChecklistPadrao(1L);

        // Then
        assertNotNull(itensDefault);
        assertTrue(itensDefault.size() > 0);
        
        // Verificar se tem itens de diferentes categorias
        boolean temVeiculo = itensDefault.stream().anyMatch(i -> i.getCategoria() == CategoriaItem.VEICULO);
        boolean temDocumentos = itensDefault.stream().anyMatch(i -> i.getCategoria() == CategoriaItem.DOCUMENTOS);
        boolean temBagagem = itensDefault.stream().anyMatch(i -> i.getCategoria() == CategoriaItem.BAGAGEM);
        
        assertTrue(temVeiculo);
        assertTrue(temDocumentos);
        assertTrue(temBagagem);
        
        verify(viagemService).buscarPorId(1L);
        verify(checklistRepository).saveAll(anyList());
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar checklist padrão para viagem inexistente")
    void shouldThrowExceptionWhenCreatingDefaultChecklistForNonExistentTrip() {
        // Given
        when(viagemService.buscarPorId(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            checklistService.criarChecklistPadrao(999L);
        });

        assertEquals("Viagem não encontrada", exception.getMessage());
        verify(viagemService).buscarPorId(999L);
        verify(checklistRepository, never()).saveAll(any());
    }

    @Test
    @DisplayName("Deve duplicar item de checklist")
    void shouldDuplicateChecklistItem() {
        // Given
        when(checklistRepository.findById(1L)).thenReturn(Optional.of(item));
        when(checklistRepository.save(any(ChecklistItem.class))).thenAnswer(invocation -> {
            ChecklistItem i = invocation.getArgument(0);
            i.setId(2L);
            return i;
        });

        // When
        ChecklistItem itemDuplicado = checklistService.duplicarItem(1L);

        // Then
        assertNotNull(itemDuplicado);
        assertEquals(item.getDescricao(), itemDuplicado.getDescricao());
        assertEquals(item.getCategoria(), itemDuplicado.getCategoria());
        assertEquals(item.isObrigatório(), itemDuplicado.isObrigatório());
        assertFalse(itemDuplicado.isConcluido()); // Novo item não concluído
        assertNull(itemDuplicado.getDataConclusao());
        
        verify(checklistRepository).findById(1L);
        verify(checklistRepository).save(any(ChecklistItem.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao duplicar item inexistente")
    void shouldThrowExceptionWhenDuplicatingNonExistentItem() {
        // Given
        when(checklistRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            checklistService.duplicarItem(999L);
        });

        assertEquals("Item não encontrado", exception.getMessage());
        verify(checklistRepository).findById(999L);
        verify(checklistRepository, never()).save(any());
    }
}