package com.travel.service;

import com.travel.entity.ChecklistItem;
import com.travel.entity.ChecklistItem.CategoriaChecklist;
import com.travel.entity.ChecklistItem.PrioridadeItem;
import com.travel.repository.ChecklistItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ChecklistService {
    
    @Autowired
    private ChecklistItemRepository checklistRepository;
    
    public List<ChecklistItem> listarPorViagem(Long viagemId) {
        return checklistRepository.findByViagemIdOrderByOrdemItem(viagemId);
    }
    
    public List<ChecklistItem> listarPorCategoria(Long viagemId, CategoriaChecklist categoria) {
        return checklistRepository.findByViagemIdAndCategoriaOrderByPrioridade(viagemId, categoria);
    }
    
    public List<ChecklistItem> listarConcluidos(Long viagemId) {
        return checklistRepository.findByViagemIdAndConcluido(viagemId, true);
    }
    
    public List<ChecklistItem> listarPendentes(Long viagemId) {
        return checklistRepository.findByViagemIdAndConcluido(viagemId, false);
    }
    
    public Optional<ChecklistItem> buscarPorId(Long id) {
        return checklistRepository.findById(id);
    }
    
    public ChecklistItem salvar(ChecklistItem item) {
        // Se não tem ordem definida, coloca como último
        if (item.getOrdemItem() == null) {
            List<ChecklistItem> itensExistentes = listarPorViagem(item.getViagem().getId());
            item.setOrdemItem(itensExistentes.size() + 1);
        }
        
        return checklistRepository.save(item);
    }
    
    public void excluir(Long id) {
        checklistRepository.deleteById(id);
    }
    
    public ChecklistItem marcarConcluido(Long id) {
        Optional<ChecklistItem> itemOpt = buscarPorId(id);
        if (itemOpt.isPresent()) {
            ChecklistItem item = itemOpt.get();
            item.setConcluido(true);
            return salvar(item);
        }
        throw new RuntimeException("Item do checklist não encontrado");
    }
    
    public ChecklistItem desmarcarConcluido(Long id) {
        Optional<ChecklistItem> itemOpt = buscarPorId(id);
        if (itemOpt.isPresent()) {
            ChecklistItem item = itemOpt.get();
            item.setConcluido(false);
            return salvar(item);
        }
        throw new RuntimeException("Item do checklist não encontrado");
    }
    
    public long contarConcluidos(Long viagemId) {
        return checklistRepository.countConcluidos(viagemId);
    }
    
    public long contarTotal(Long viagemId) {
        return checklistRepository.countTotal(viagemId);
    }
    
    public Double calcularPercentualConcluido(Long viagemId) {
        // Verificar se existem itens para a viagem
        long totalItens = contarTotal(viagemId);
        if (totalItens == 0) {
            return 0.0; // Retorna 0% se não há itens
        }
        
        Double percentual = checklistRepository.calcularPercentualConcluido(viagemId);
        return percentual != null ? percentual : 0.0;
    }
    
    public void criarChecklistPadrao(Long viagemId) {
        List<String[]> itensPadrao = Arrays.asList(
            // [descrição, categoria, prioridade]
            new String[]{"CNH válida", "DOCUMENTOS", "CRITICA"},
            new String[]{"Documento do veículo", "DOCUMENTOS", "CRITICA"},
            new String[]{"Seguro do veículo em dia", "DOCUMENTOS", "CRITICA"},
            new String[]{"RG ou CPF", "DOCUMENTOS", "ALTA"},
            
            new String[]{"Verificar óleo do motor", "VEICULO", "ALTA"},
            new String[]{"Verificar água do radiador", "VEICULO", "ALTA"},
            new String[]{"Verificar pressão dos pneus", "VEICULO", "ALTA"},
            new String[]{"Verificar freios", "VEICULO", "CRITICA"},
            new String[]{"Combustível completo", "VEICULO", "ALTA"},
            
            new String[]{"Roupas para a viagem", "BAGAGEM", "MEDIA"},
            new String[]{"Medicamentos pessoais", "BAGAGEM", "ALTA"},
            new String[]{"Carregadores de celular", "BAGAGEM", "MEDIA"},
            new String[]{"Produtos de higiene", "BAGAGEM", "MEDIA"},
            
            new String[]{"Kit de primeiros socorros", "EMERGENCIA", "ALTA"},
            new String[]{"Triângulo de segurança", "EMERGENCIA", "CRITICA"},
            new String[]{"Chave de roda", "EMERGENCIA", "ALTA"},
            new String[]{"Macaco", "EMERGENCIA", "ALTA"},
            new String[]{"Pneu reserva", "EMERGENCIA", "CRITICA"},
            
            new String[]{"Dinheiro em espécie", "FINANCEIRO", "ALTA"},
            new String[]{"Cartões de crédito/débito", "FINANCEIRO", "ALTA"},
            
            new String[]{"GPS ou mapa da região", "EQUIPAMENTOS", "MEDIA"},
            new String[]{"Lanterna", "EQUIPAMENTOS", "MEDIA"},
            new String[]{"Água para beber", "OUTROS", "MEDIA"},
            new String[]{"Snacks para viagem", "OUTROS", "BAIXA"}
        );
        
        int ordem = 1;
        for (String[] itemData : itensPadrao) {
            ChecklistItem item = new ChecklistItem();
            item.setDescricao(itemData[0]);
            item.setCategoria(CategoriaChecklist.valueOf(itemData[1]));
            item.setPrioridade(PrioridadeItem.valueOf(itemData[2]));
            item.setOrdemItem(ordem++);
            
            salvar(item);
        }
    }
}