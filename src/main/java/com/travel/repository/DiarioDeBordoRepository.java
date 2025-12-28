package com.travel.repository;

import com.travel.entity.DiarioDeBordo;
import com.travel.entity.DiarioDeBordo.TipoEntrada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DiarioDeBordoRepository extends JpaRepository<DiarioDeBordo, Long> {
    
    List<DiarioDeBordo> findByViagemIdOrderByDataHora(Long viagemId);
    
    List<DiarioDeBordo> findByViagemIdAndTipoEntrada(Long viagemId, TipoEntrada tipoEntrada);
    
    List<DiarioDeBordo> findByDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);
    
    @Query("SELECT d FROM DiarioDeBordo d WHERE d.viagem.id = :viagemId ORDER BY d.dataHora DESC")
    List<DiarioDeBordo> findByViagemIdOrderByDataHoraDesc(@Param("viagemId") Long viagemId);
    
    @Query("SELECT d FROM DiarioDeBordo d WHERE d.viagem.id = :viagemId AND d.quilometragem IS NOT NULL ORDER BY d.dataHora")
    List<DiarioDeBordo> findRegistrosComQuilometragem(@Param("viagemId") Long viagemId);
    
    @Query("SELECT d FROM DiarioDeBordo d WHERE d.viagem.id = :viagemId AND d.latitude IS NOT NULL AND d.longitude IS NOT NULL ORDER BY d.dataHora")
    List<DiarioDeBordo> findRegistrosComLocalizacao(@Param("viagemId") Long viagemId);
    
    @Query("SELECT COUNT(d) FROM DiarioDeBordo d WHERE d.viagem.id = :viagemId")
    long countByViagemId(@Param("viagemId") Long viagemId);
    
    @Query("SELECT d FROM DiarioDeBordo d WHERE d.viagem.id = :viagemId AND d.dataHora = " +
           "(SELECT MAX(d2.dataHora) FROM DiarioDeBordo d2 WHERE d2.viagem.id = :viagemId)")
    DiarioDeBordo findUltimoRegistro(@Param("viagemId") Long viagemId);
}