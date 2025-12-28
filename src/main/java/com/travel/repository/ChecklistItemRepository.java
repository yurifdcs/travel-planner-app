package com.travel.repository;

import com.travel.entity.ChecklistItem;
import com.travel.entity.ChecklistItem.CategoriaChecklist;
import com.travel.entity.ChecklistItem.PrioridadeItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChecklistItemRepository extends JpaRepository<ChecklistItem, Long> {
    
    List<ChecklistItem> findByViagemIdOrderByOrdemItem(Long viagemId);
    
    List<ChecklistItem> findByViagemIdAndConcluido(Long viagemId, Boolean concluido);
    
    List<ChecklistItem> findByViagemIdAndCategoria(Long viagemId, CategoriaChecklist categoria);
    
    List<ChecklistItem> findByViagemIdAndPrioridade(Long viagemId, PrioridadeItem prioridade);
    
    @Query("SELECT c FROM ChecklistItem c WHERE c.viagem.id = :viagemId AND c.categoria = :categoria ORDER BY c.prioridade DESC, c.ordemItem")
    List<ChecklistItem> findByViagemIdAndCategoriaOrderByPrioridade(@Param("viagemId") Long viagemId, @Param("categoria") CategoriaChecklist categoria);
    
    @Query("SELECT COUNT(c) FROM ChecklistItem c WHERE c.viagem.id = :viagemId AND c.concluido = true")
    long countConcluidos(@Param("viagemId") Long viagemId);
    
    @Query("SELECT COUNT(c) FROM ChecklistItem c WHERE c.viagem.id = :viagemId")
    long countTotal(@Param("viagemId") Long viagemId);
    
    @Query("SELECT CASE WHEN (SELECT COUNT(ci) FROM ChecklistItem ci WHERE ci.viagem.id = :viagemId) = 0 THEN 0.0 " +
           "ELSE (COUNT(c) * 100.0 / (SELECT COUNT(ci) FROM ChecklistItem ci WHERE ci.viagem.id = :viagemId)) END " +
           "FROM ChecklistItem c WHERE c.viagem.id = :viagemId AND c.concluido = true")
    Double calcularPercentualConcluido(@Param("viagemId") Long viagemId);
}