package com.travel.repository;

import com.travel.entity.Parada;
import com.travel.entity.Parada.TipoParada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParadaRepository extends JpaRepository<Parada, Long> {
    
    List<Parada> findByViagemIdOrderByOrdemParada(Long viagemId);
    
    List<Parada> findByViagemIdAndTipo(Long viagemId, TipoParada tipo);
    
    List<Parada> findByTipo(TipoParada tipo);
    
    @Query("SELECT p FROM Parada p WHERE p.viagem.id = :viagemId AND p.dataChegada IS NOT NULL ORDER BY p.dataChegada")
    List<Parada> findParadasVisitadas(@Param("viagemId") Long viagemId);
    
    @Query("SELECT p FROM Parada p WHERE p.viagem.id = :viagemId AND p.dataChegada IS NULL ORDER BY p.ordemParada")
    List<Parada> findParadasPendentes(@Param("viagemId") Long viagemId);
    
    @Query("SELECT COUNT(p) FROM Parada p WHERE p.viagem.id = :viagemId AND p.tipo = :tipo")
    long countByViagemIdAndTipo(@Param("viagemId") Long viagemId, @Param("tipo") TipoParada tipo);
}