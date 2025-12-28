package com.travel.service;

import com.travel.entity.DiarioDeBordo;
import com.travel.entity.DiarioDeBordo.TipoEntrada;
import com.travel.repository.DiarioDeBordoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DiarioBordoService {

    @Autowired
    private DiarioDeBordoRepository diarioRepository;

    public List<DiarioDeBordo> listarPorViagem(Long viagemId) {
        return diarioRepository.findByViagemIdOrderByDataHora(viagemId);
    }

    public List<DiarioDeBordo> listarPorViagemDesc(Long viagemId) {
        return diarioRepository.findByViagemIdOrderByDataHoraDesc(viagemId);
    }

    public Optional<DiarioDeBordo> buscarPorId(Long id) {
        return diarioRepository.findById(id);
    }

    public DiarioDeBordo salvar(DiarioDeBordo diario) {
        if (diario.getDataHora() == null) {
            diario.setDataHora(LocalDateTime.now());
        }

        return diarioRepository.save(diario);
    }

    public void excluir(Long id) {
        diarioRepository.deleteById(id);
    }

    public DiarioDeBordo criarRegistro(Long viagemId, String cidadeAtual, String observacoes) {
        DiarioDeBordo diario = new DiarioDeBordo(cidadeAtual, observacoes);
        return salvar(diario);
    }

    public DiarioDeBordo adicionarLocalizacao(Long id, Double latitude, Double longitude) {
        Optional<DiarioDeBordo> diarioOpt = buscarPorId(id);
        if (diarioOpt.isPresent()) {
            DiarioDeBordo diario = diarioOpt.get();
            diario.setLatitude(latitude);
            diario.setLongitude(longitude);
            return salvar(diario);
        }
        throw new RuntimeException("Registro do diário não encontrado");
    }

    public List<DiarioDeBordo> listarComQuilometragem(Long viagemId) {
        return diarioRepository.findRegistrosComQuilometragem(viagemId);
    }

    public List<DiarioDeBordo> listarComLocalizacao(Long viagemId) {
        return diarioRepository.findRegistrosComLocalizacao(viagemId);
    }

    public long contarRegistros(Long viagemId) {
        return diarioRepository.countByViagemId(viagemId);
    }

    public DiarioDeBordo obterUltimoRegistro(Long viagemId) {
        return diarioRepository.findUltimoRegistro(viagemId);
    }

    public List<DiarioDeBordo> listarPorPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        return diarioRepository.findByDataHoraBetween(inicio, fim);
    }

    public List<DiarioDeBordo> listarPorTipoEntrada(Long viagemId, TipoEntrada tipo) {
        return diarioRepository.findByViagemIdAndTipoEntrada(viagemId, tipo);
    }

    public DiarioDeBordo atualizarQuilometragem(Long id, Double quilometragem) {
        Optional<DiarioDeBordo> diarioOpt = buscarPorId(id);
        if (diarioOpt.isPresent()) {
            DiarioDeBordo diario = diarioOpt.get();
            diario.setQuilometragem(quilometragem);
            return salvar(diario);
        }
        throw new RuntimeException("Registro do diário não encontrado");
    }

    public DiarioDeBordo atualizarCondicoesViagem(Long id, String clima, String estrada, Double velocidadeMedia) {
        Optional<DiarioDeBordo> diarioOpt = buscarPorId(id);
        if (diarioOpt.isPresent()) {
            DiarioDeBordo diario = diarioOpt.get();
            diario.setCondicaoClima(clima);
            diario.setCondicaoEstrada(estrada);
            diario.setVelocidadeMedia(velocidadeMedia);
            return salvar(diario);
        }
        throw new RuntimeException("Registro do diário não encontrado");
    }
}