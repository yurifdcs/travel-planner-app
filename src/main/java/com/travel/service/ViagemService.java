package com.travel.service;

import com.travel.entity.Viagem;
import com.travel.entity.Viagem.StatusViagem;
import com.travel.repository.ViagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ViagemService {
    
    @Autowired
    private ViagemRepository viagemRepository;
    
    @Autowired
    private RotaService rotaService;
    
    public List<Viagem> listarTodas() {
        return viagemRepository.findAll();
    }
    
    public List<Viagem> listarPorStatus(StatusViagem status) {
        return viagemRepository.findByStatus(status);
    }
    
    public Optional<Viagem> buscarPorId(Long id) {
        return viagemRepository.findById(id);
    }
    
    public Viagem salvar(Viagem viagem) {
        if (viagem.getId() == null) {
            viagem.setDataCriacao(LocalDateTime.now());
            viagem.setStatus(StatusViagem.PLANEJAMENTO);
        }
        return viagemRepository.save(viagem);
    }
    
    public Viagem criarViagem(String origem, String destino, Double consumoMedio, Double precoCombustivel) {
        Viagem viagem = new Viagem(origem, destino, consumoMedio, precoCombustivel);
        
        // Calcular rota e distância
        try {
            Double distancia = rotaService.calcularDistancia(origem, destino);
            viagem.setDistanciaKm(distancia);
            
            Double tempoEstimado = rotaService.calcularTempoViagem(origem, destino);
            viagem.setTempoEstimadoHoras(tempoEstimado);
            
            viagem.calcularCustoEstimado();
        } catch (Exception e) {
            // Log do erro, mas continua criando a viagem
            System.err.println("Erro ao calcular rota: " + e.getMessage());
        }
        
        return salvar(viagem);
    }
    
    public Viagem iniciarViagem(Long id) {
        Optional<Viagem> viagemOpt = buscarPorId(id);
        if (viagemOpt.isPresent()) {
            Viagem viagem = viagemOpt.get();
            viagem.setStatus(StatusViagem.EM_ANDAMENTO);
            viagem.setDataInicio(LocalDateTime.now());
            return salvar(viagem);
        }
        throw new RuntimeException("Viagem não encontrada");
    }
    
    public Viagem finalizarViagem(Long id) {
        Optional<Viagem> viagemOpt = buscarPorId(id);
        if (viagemOpt.isPresent()) {
            Viagem viagem = viagemOpt.get();
            viagem.setStatus(StatusViagem.CONCLUIDA);
            viagem.setDataFim(LocalDateTime.now());
            return salvar(viagem);
        }
        throw new RuntimeException("Viagem não encontrada");
    }
    
    public void excluir(Long id) {
        viagemRepository.deleteById(id);
    }
    
    public List<Viagem> buscarPorOrigemEDestino(String origem, String destino) {
        return viagemRepository.findByOrigemAndDestino(origem, destino);
    }
    
    public List<Viagem> buscarPorPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        return viagemRepository.findByDataCriacaoBetween(inicio, fim);
    }
    
    public long contarPorStatus(StatusViagem status) {
        return viagemRepository.countByStatus(status);
    }
    
    public Double calcularCustoTotalViagensCompletas() {
        return viagemRepository.somarCustoViagensCompletas();
    }
    
    public Double calcularMediaDistanciaViagens() {
        return viagemRepository.mediaDistanciaViagens();
    }
    
    public Viagem atualizarCustoEstimado(Long id, Double novoPreco) {
        Optional<Viagem> viagemOpt = buscarPorId(id);
        if (viagemOpt.isPresent()) {
            Viagem viagem = viagemOpt.get();
            viagem.setPrecoCombustivel(novoPreco);
            viagem.calcularCustoEstimado();
            return salvar(viagem);
        }
        throw new RuntimeException("Viagem não encontrada");
    }
}