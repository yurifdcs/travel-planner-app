package com.travel.repository;

import com.travel.entity.Viagem;
import com.travel.entity.Viagem.StatusViagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ViagemRepository extends JpaRepository<Viagem, Long> {
    
    List<Viagem> findByStatus(StatusViagem status);
    
    List<Viagem> findByOrigemIgnoreCaseContaining(String origem);
    
    List<Viagem> findByDestinoIgnoreCaseContaining(String destino);
    
    List<Viagem> findByDataCriacaoBetween(LocalDateTime inicio, LocalDateTime fim);
    
    @Query("SELECT v FROM Viagem v WHERE v.origem LIKE %:origem% AND v.destino LIKE %:destino%")
    List<Viagem> findByOrigemAndDestino(@Param("origem") String origem, @Param("destino") String destino);
    
    @Query("SELECT v FROM Viagem v WHERE v.status = :status ORDER BY v.dataCriacao DESC")
    List<Viagem> findByStatusOrderByDataCriacaoDesc(@Param("status") StatusViagem status);
    
    @Query("SELECT COUNT(v) FROM Viagem v WHERE v.status = :status")
    long countByStatus(@Param("status") StatusViagem status);
    
    @Query("SELECT SUM(v.custoEstimado) FROM Viagem v WHERE v.status = 'CONCLUIDA'")
    Double somarCustoViagensCompletas();
    
    @Query("SELECT AVG(v.distanciaKm) FROM Viagem v WHERE v.distanciaKm IS NOT NULL")
    Double mediaDistanciaViagens();
}