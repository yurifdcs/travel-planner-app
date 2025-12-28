package com.travel.controller;

import com.travel.entity.Viagem;
import com.travel.entity.Viagem.StatusViagem;
import com.travel.service.ViagemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
//import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/viagens")
public class ViagemController {
    
    @Autowired
    private ViagemService viagemService;
    
    @GetMapping
    public List<Viagem> listarTodas() {
        return viagemService.listarTodas();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Viagem> buscarPorId(@PathVariable Long id) {
        Optional<Viagem> viagem = viagemService.buscarPorId(id);
        return viagem.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/status/{status}")
    public List<Viagem> listarPorStatus(@PathVariable StatusViagem status) {
        return viagemService.listarPorStatus(status);
    }
    
    @PostMapping
    public Viagem criar(@Valid @RequestBody Viagem viagem) {
        return viagemService.salvar(viagem);
    }
    
    @PostMapping("/calcular")
    public Viagem criarComCalculo(@RequestParam String origem,
                                  @RequestParam String destino,
                                  @RequestParam Double consumoMedio,
                                  @RequestParam Double precoCombustivel) {
        return viagemService.criarViagem(origem, destino, consumoMedio, precoCombustivel);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Viagem> atualizar(@PathVariable Long id, @Valid @RequestBody Viagem viagemAtualizada) {
        Optional<Viagem> viagemExistente = viagemService.buscarPorId(id);
        if (viagemExistente.isPresent()) {
            viagemAtualizada.setId(id);
            Viagem viagem = viagemService.salvar(viagemAtualizada);
            return ResponseEntity.ok(viagem);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PutMapping("/{id}/iniciar")
    public ResponseEntity<Viagem> iniciarViagem(@PathVariable Long id) {
        try {
            Viagem viagem = viagemService.iniciarViagem(id);
            return ResponseEntity.ok(viagem);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}/finalizar")
    public ResponseEntity<Viagem> finalizarViagem(@PathVariable Long id) {
        try {
            Viagem viagem = viagemService.finalizarViagem(id);
            return ResponseEntity.ok(viagem);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}/custo")
    public ResponseEntity<Viagem> atualizarCusto(@PathVariable Long id, @RequestParam Double novoPreco) {
        try {
            Viagem viagem = viagemService.atualizarCustoEstimado(id, novoPreco);
            return ResponseEntity.ok(viagem);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (viagemService.buscarPorId(id).isPresent()) {
            viagemService.excluir(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/buscar")
    public List<Viagem> buscarPorOrigemEDestino(@RequestParam String origem, @RequestParam String destino) {
        return viagemService.buscarPorOrigemEDestino(origem, destino);
    }
    
    @GetMapping("/estatisticas/total")
    public long contarPorStatus(@RequestParam StatusViagem status) {
        return viagemService.contarPorStatus(status);
    }
    
    @GetMapping("/estatisticas/custo-total")
    public ResponseEntity<Double> calcularCustoTotal() {
        Double custoTotal = viagemService.calcularCustoTotalViagensCompletas();
        return ResponseEntity.ok(custoTotal != null ? custoTotal : 0.0);
    }
    
    @GetMapping("/estatisticas/media-distancia")
    public ResponseEntity<Double> calcularMediaDistancia() {
        Double mediaDistancia = viagemService.calcularMediaDistanciaViagens();
        return ResponseEntity.ok(mediaDistancia != null ? mediaDistancia : 0.0);
    }
}