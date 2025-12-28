package com.travel.repository;

import com.travel.entity.Abastecimento;
import com.travel.entity.Abastecimento.TipoCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AbastecimentoRepository extends JpaRepository<Abastecimento, Long> {
    
    List<Abastecimento> findByViagemIdOrderByDataAbastecimento(Long viagemId);
    
    List<Abastecimento> findByViagemIdAndTipoCombustivel(Long viagemId, TipoCombustivel tipoCombustivel);
    
    List<Abastecimento> findByDataAbastecimentoBetween(LocalDateTime inicio, LocalDateTime fim);
    
    @Query("SELECT SUM(a.valorTotal) FROM Abastecimento a WHERE a.viagem.id = :viagemId")
    Double somarValorTotalPorViagem(@Param("viagemId") Long viagemId);
    
    @Query("SELECT SUM(a.litros) FROM Abastecimento a WHERE a.viagem.id = :viagemId")
    Double somarLitrosPorViagem(@Param("viagemId") Long viagemId);
    
    @Query("SELECT AVG(a.consumoReal) FROM Abastecimento a WHERE a.viagem.id = :viagemId AND a.consumoReal IS NOT NULL")
    Double calcularConsumoMedioPorViagem(@Param("viagemId") Long viagemId);
    
    @Query("SELECT AVG(a.precoPorLitro) FROM Abastecimento a WHERE a.viagem.id = :viagemId AND a.precoPorLitro IS NOT NULL")
    Double calcularPrecoMedioPorViagem(@Param("viagemId") Long viagemId);
    
    @Query("SELECT a FROM Abastecimento a WHERE a.viagem.id = :viagemId ORDER BY a.dataAbastecimento DESC")
    List<Abastecimento> findUltimosAbastecimentos(@Param("viagemId") Long viagemId);
}