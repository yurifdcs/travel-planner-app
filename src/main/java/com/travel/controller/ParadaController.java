package com.travel.controller;

import com.travel.entity.Parada;
import com.travel.entity.Parada.TipoParada;
import com.travel.service.ParadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/paradas")
public class ParadaController {
    
    @Autowired
    private ParadaService paradaService;
    
    @GetMapping("/viagem/{viagemId}")
    public List<Parada> listarPorViagem(@PathVariable Long viagemId) {
        return paradaService.listarPorViagem(viagemId);
    }
    
    @GetMapping("/viagem/{viagemId}/tipo/{tipo}")
    public List<Parada> listarPorViagemETipo(@PathVariable Long viagemId, @PathVariable TipoParada tipo) {
        return paradaService.listarPorViagemETipo(viagemId, tipo);
    }
    
    @GetMapping("/viagem/{viagemId}/visitadas")
    public List<Parada> listarVisitadas(@PathVariable Long viagemId) {
        return paradaService.listarParadasVisitadas(viagemId);
    }
    
    @GetMapping("/viagem/{viagemId}/pendentes")
    public List<Parada> listarPendentes(@PathVariable Long viagemId) {
        return paradaService.listarParadasPendentes(viagemId);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Parada> buscarPorId(@PathVariable Long id) {
        Optional<Parada> parada = paradaService.buscarPorId(id);
        return parada.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public Parada criar(@Valid @RequestBody Parada parada) {
        return paradaService.salvar(parada);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Parada> atualizar(@PathVariable Long id, @Valid @RequestBody Parada paradaAtualizada) {
        Optional<Parada> paradaExistente = paradaService.buscarPorId(id);
        if (paradaExistente.isPresent()) {
            paradaAtualizada.setId(id);
            Parada parada = paradaService.salvar(paradaAtualizada);
            return ResponseEntity.ok(parada);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PutMapping("/{id}/chegada")
    public ResponseEntity<Parada> marcarChegada(@PathVariable Long id) {
        try {
            Parada parada = paradaService.marcarChegada(id);
            return ResponseEntity.ok(parada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}/saida")
    public ResponseEntity<Parada> marcarSaida(@PathVariable Long id) {
        try {
            Parada parada = paradaService.marcarSaida(id);
            return ResponseEntity.ok(parada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/viagem/{viagemId}/reordenar")
    public ResponseEntity<Void> reordenarParadas(@PathVariable Long viagemId, @RequestBody List<Long> novaOrdem) {
        paradaService.reordenarParadas(viagemId, novaOrdem);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (paradaService.buscarPorId(id).isPresent()) {
            paradaService.excluir(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/viagem/{viagemId}/estatisticas/{tipo}")
    public long contarPorTipo(@PathVariable Long viagemId, @PathVariable TipoParada tipo) {
        return paradaService.contarPorTipo(viagemId, tipo);
    }
}