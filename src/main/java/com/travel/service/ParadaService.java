package com.travel.service;

import com.travel.entity.Parada;
import com.travel.entity.Parada.TipoParada;
import com.travel.repository.ParadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ParadaService {
    
    @Autowired
    private ParadaRepository paradaRepository;
    
    public List<Parada> listarPorViagem(Long viagemId) {
        return paradaRepository.findByViagemIdOrderByOrdemParada(viagemId);
    }
    
    public List<Parada> listarPorViagemETipo(Long viagemId, TipoParada tipo) {
        return paradaRepository.findByViagemIdAndTipo(viagemId, tipo);
    }
    
    public Optional<Parada> buscarPorId(Long id) {
        return paradaRepository.findById(id);
    }
    
    public Parada salvar(Parada parada) {
        // Se não tem ordem definida, coloca como última
        if (parada.getOrdemParada() == null) {
            List<Parada> paradasExistentes = listarPorViagem(parada.getViagem().getId());
            parada.setOrdemParada(paradasExistentes.size() + 1);
        }
        
        return paradaRepository.save(parada);
    }
    
    public void excluir(Long id) {
        paradaRepository.deleteById(id);
    }
    
    public Parada marcarChegada(Long id) {
        Optional<Parada> paradaOpt = buscarPorId(id);
        if (paradaOpt.isPresent()) {
            Parada parada = paradaOpt.get();
            parada.setDataChegada(LocalDateTime.now());
            return salvar(parada);
        }
        throw new RuntimeException("Parada não encontrada");
    }
    
    public Parada marcarSaida(Long id) {
        Optional<Parada> paradaOpt = buscarPorId(id);
        if (paradaOpt.isPresent()) {
            Parada parada = paradaOpt.get();
            parada.setDataSaida(LocalDateTime.now());
            
            // Calcular tempo de permanência
            if (parada.getDataChegada() != null) {
                long minutos = java.time.Duration.between(
                    parada.getDataChegada(), 
                    parada.getDataSaida()
                ).toMinutes();
                parada.setTempoPermanenciaMinutos((int) minutos);
            }
            
            return salvar(parada);
        }
        throw new RuntimeException("Parada não encontrada");
    }
    
    public List<Parada> listarParadasVisitadas(Long viagemId) {
        return paradaRepository.findParadasVisitadas(viagemId);
    }
    
    public List<Parada> listarParadasPendentes(Long viagemId) {
        return paradaRepository.findParadasPendentes(viagemId);
    }
    
    public long contarPorTipo(Long viagemId, TipoParada tipo) {
        return paradaRepository.countByViagemIdAndTipo(viagemId, tipo);
    }
    
    public void reordenarParadas(Long viagemId, List<Long> novaOrdem) {
        for (int i = 0; i < novaOrdem.size(); i++) {
            Long paradaId = novaOrdem.get(i);
            Optional<Parada> paradaOpt = buscarPorId(paradaId);
            if (paradaOpt.isPresent()) {
                Parada parada = paradaOpt.get();
                parada.setOrdemParada(i + 1);
                paradaRepository.save(parada);
            }
        }
    }
}