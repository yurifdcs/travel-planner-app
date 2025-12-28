package com.travel.service;

import com.travel.entity.Abastecimento;
import com.travel.entity.Abastecimento.TipoCombustivel;
import com.travel.repository.AbastecimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AbastecimentoService {
    
    @Autowired
    private AbastecimentoRepository abastecimentoRepository;
    
    public List<Abastecimento> listarPorViagem(Long viagemId) {
        return abastecimentoRepository.findByViagemIdOrderByDataAbastecimento(viagemId);
    }
    
    public List<Abastecimento> listarPorViagemETipo(Long viagemId, TipoCombustivel tipo) {
        return abastecimentoRepository.findByViagemIdAndTipoCombustivel(viagemId, tipo);
    }
    
    public Optional<Abastecimento> buscarPorId(Long id) {
        return abastecimentoRepository.findById(id);
    }
    
    public Abastecimento salvar(Abastecimento abastecimento) {
        // Calcular preço por litro se não foi informado
        if (abastecimento.getPrecoPorLitro() == null && 
            abastecimento.getLitros() != null && 
            abastecimento.getValorTotal() != null &&
            abastecimento.getLitros() > 0) {
            
            double precoPorLitro = abastecimento.getValorTotal() / abastecimento.getLitros();
            abastecimento.setPrecoPorLitro(precoPorLitro);
        }
        
        // Calcular consumo real se possível
        calcularConsumoReal(abastecimento);
        
        return abastecimentoRepository.save(abastecimento);
    }
    
    public void excluir(Long id) {
        abastecimentoRepository.deleteById(id);
    }
    
    public Double calcularValorTotalGasto(Long viagemId) {
        return abastecimentoRepository.somarValorTotalPorViagem(viagemId);
    }
    
    public Double calcularTotalLitros(Long viagemId) {
        return abastecimentoRepository.somarLitrosPorViagem(viagemId);
    }
    
    public Double calcularConsumoMedio(Long viagemId) {
        return abastecimentoRepository.calcularConsumoMedioPorViagem(viagemId);
    }
    
    public Double calcularPrecoMedio(Long viagemId) {
        return abastecimentoRepository.calcularPrecoMedioPorViagem(viagemId);
    }
    
    public List<Abastecimento> listarUltimos(Long viagemId) {
        return abastecimentoRepository.findUltimosAbastecimentos(viagemId);
    }
    
    public List<Abastecimento> listarPorPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        return abastecimentoRepository.findByDataAbastecimentoBetween(inicio, fim);
    }
    
    private void calcularConsumoReal(Abastecimento abastecimento) {
        if (abastecimento.getQuilometragemAtual() != null && 
            abastecimento.getQuilometragemAnterior() != null &&
            abastecimento.getLitros() != null && 
            abastecimento.getLitros() > 0) {
            
            double distancia = abastecimento.getQuilometragemAtual() - abastecimento.getQuilometragemAnterior();
            if (distancia > 0) {
                abastecimento.setDistanciaPercorrida(distancia);
                double consumo = distancia / abastecimento.getLitros();
                abastecimento.setConsumoReal(consumo);
            }
        }
    }
    
    public void atualizarQuilometragemAnterior(Long viagemId) {
        List<Abastecimento> abastecimentos = listarPorViagem(viagemId);
        
        for (int i = 1; i < abastecimentos.size(); i++) {
            Abastecimento atual = abastecimentos.get(i);
            Abastecimento anterior = abastecimentos.get(i - 1);
            
            if (atual.getQuilometragemAnterior() == null && anterior.getQuilometragemAtual() != null) {
                atual.setQuilometragemAnterior(anterior.getQuilometragemAtual());
                salvar(atual);
            }
        }
    }
}