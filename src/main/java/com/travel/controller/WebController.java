package com.travel.controller;

import com.travel.entity.Viagem;
import com.travel.entity.Viagem.StatusViagem;
import com.travel.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class WebController {
    
    @Autowired
    private ViagemService viagemService;
    
    @Autowired
    private ParadaService paradaService;
    
    @Autowired
    private AbastecimentoService abastecimentoService;
    
    @Autowired
    private ChecklistService checklistService;
    
    @Autowired
    private DiarioBordoService diarioBordoService;
    
    @Autowired
    private FeatureFlagService featureFlagService;
    
    @Autowired
    private MenuDeFuncionalidadesService menuService;
    
    // Página inicial (Dashboard)
    @GetMapping("/")
    public String dashboard(Model model) {
        // Verificar se dashboard está habilitado
        if (!featureFlagService.isDashboardEnabled()) {
            return "redirect:/viagens";
        }
        
        // Estatísticas para o dashboard (se habilitadas)
        if (featureFlagService.isDashboardStatsEnabled()) {
            List<Viagem> viagensRecentes = viagemService.listarPorStatus(StatusViagem.PLANEJAMENTO);
            long viagensEmAndamento = viagemService.contarPorStatus(StatusViagem.EM_ANDAMENTO);
            long viagensConcluidas = viagemService.contarPorStatus(StatusViagem.CONCLUIDA);
            Double custoTotal = viagemService.calcularCustoTotalViagensCompletas();
            
            model.addAttribute("viagensRecentes", viagensRecentes);
            model.addAttribute("viagensEmAndamento", viagensEmAndamento);
            model.addAttribute("viagensConcluidas", viagensConcluidas);
            model.addAttribute("custoTotal", custoTotal != null ? custoTotal : 0.0);
        }
        
        // Adicionar flags para o template
        model.addAttribute("showStats", featureFlagService.isDashboardStatsEnabled());
        model.addAttribute("showCharts", featureFlagService.isDashboardChartsEnabled());
        model.addAttribute("showMap", featureFlagService.isDashboardMapEnabled());
        
        // Formulário para nova viagem (se módulo de viagem estiver habilitado)
        if (featureFlagService.isViagemEnabled()) {
            model.addAttribute("novaViagem", new Viagem());
        }
        
        return "dashboard";
    }
    
    // Página de cálculo de rota
    @PostMapping("/calcular-rota")
    public String calcularRota(@ModelAttribute Viagem viagem, Model model) {
        try {
            Viagem viagemCriada = viagemService.criarViagem(
                viagem.getOrigem(), 
                viagem.getDestino(), 
                viagem.getConsumoMedio(), 
                viagem.getPrecoCombustivel()
            );
            
            return "redirect:/viagem/" + viagemCriada.getId() + "/rota";
        } catch (Exception e) {
            model.addAttribute("erro", "Erro ao calcular rota: " + e.getMessage());
            return "dashboard";
        }
    }
    
    // Página de detalhes da viagem e rota
    @GetMapping("/viagem/{id}")
    public String detalhesViagem(@PathVariable Long id, Model model) {
        Optional<Viagem> viagemOpt = viagemService.buscarPorId(id);
        if (viagemOpt.isPresent()) {
            Viagem viagem = viagemOpt.get();
            model.addAttribute("viagem", viagem);
            model.addAttribute("paradas", paradaService.listarPorViagem(id));
            model.addAttribute("abastecimentos", abastecimentoService.listarPorViagem(id));
            model.addAttribute("checklist", checklistService.listarPorViagem(id));
            model.addAttribute("diarios", diarioBordoService.listarPorViagemDesc(id));
            
            // Estatísticas da viagem
            Double gastoTotal = abastecimentoService.calcularValorTotalGasto(id);
            Double percentualChecklist = checklistService.calcularPercentualConcluido(id);
            
            model.addAttribute("gastoTotal", gastoTotal != null ? gastoTotal : 0.0);
            model.addAttribute("percentualChecklist", percentualChecklist != null ? percentualChecklist : 0.0);
            
            return "viagem-detalhes";
        }
        return "redirect:/";
    }
    
    // Página da rota com mapa
    @GetMapping("/viagem/{id}/rota")
    public String rotaViagem(@PathVariable Long id, Model model) {
        Optional<Viagem> viagemOpt = viagemService.buscarPorId(id);
        if (viagemOpt.isPresent()) {
            Viagem viagem = viagemOpt.get();
            model.addAttribute("viagem", viagem);
            model.addAttribute("paradas", paradaService.listarPorViagem(id));
            return "rota";
        }
        return "redirect:/";
    }
    
    // Página do checklist
    @GetMapping("/viagem/{id}/checklist")
    public String checklistViagem(@PathVariable Long id, Model model) {
        Optional<Viagem> viagemOpt = viagemService.buscarPorId(id);
        if (viagemOpt.isPresent()) {
            Viagem viagem = viagemOpt.get();
            model.addAttribute("viagem", viagem);
            model.addAttribute("checklist", checklistService.listarPorViagem(id));
            
            Double percentualConcluido = checklistService.calcularPercentualConcluido(id);
            model.addAttribute("percentualConcluido", percentualConcluido != null ? percentualConcluido : 0.0);
            
            return "checklist";
        }
        return "redirect:/";
    }
    
    // Página do diário de bordo
    @GetMapping("/viagem/{id}/diario")
    public String diarioViagem(@PathVariable Long id, Model model) {
        Optional<Viagem> viagemOpt = viagemService.buscarPorId(id);
        if (viagemOpt.isPresent()) {
            Viagem viagem = viagemOpt.get();
            model.addAttribute("viagem", viagem);
            model.addAttribute("diarios", diarioBordoService.listarPorViagemDesc(id));
            model.addAttribute("totalRegistros", diarioBordoService.contarRegistros(id));
            
            return "diario-bordo";
        }
        return "redirect:/";
    }
    
    // Página de custos e abastecimentos
    @GetMapping("/viagem/{id}/custos")
    public String custosViagem(@PathVariable Long id, Model model) {
        Optional<Viagem> viagemOpt = viagemService.buscarPorId(id);
        if (viagemOpt.isPresent()) {
            Viagem viagem = viagemOpt.get();
            model.addAttribute("viagem", viagem);
            model.addAttribute("abastecimentos", abastecimentoService.listarPorViagem(id));
            
            // Estatísticas de custos
            Double valorTotal = abastecimentoService.calcularValorTotalGasto(id);
            Double totalLitros = abastecimentoService.calcularTotalLitros(id);
            Double consumoMedio = abastecimentoService.calcularConsumoMedio(id);
            Double precoMedio = abastecimentoService.calcularPrecoMedio(id);
            
            model.addAttribute("valorTotal", valorTotal != null ? valorTotal : 0.0);
            model.addAttribute("totalLitros", totalLitros != null ? totalLitros : 0.0);
            model.addAttribute("consumoMedio", consumoMedio != null ? consumoMedio : 0.0);
            model.addAttribute("precoMedio", precoMedio != null ? precoMedio : 0.0);
            
            // Comparação com estimativa inicial
            if (viagem.getCustoEstimado() != null && valorTotal != null) {
                double diferenca = valorTotal - viagem.getCustoEstimado();
                model.addAttribute("diferencaCusto", diferenca);
                model.addAttribute("percentualDiferenca", (diferenca / viagem.getCustoEstimado()) * 100);
            }
            
            return "custos";
        }
        return "redirect:/";
    }
    
    // Página de todas as viagens
    @GetMapping("/viagens")
    public String listarViagens(Model model) {
        model.addAttribute("viagens", viagemService.listarTodas());
        return "viagens";
    }
    
    // Página do Menu Dinâmico
    @GetMapping("/menu-dinamico")
    public String menuDinamico(Model model) {
        // Adicionar informações do menu para o template
        model.addAttribute("totalFuncionalidades", menuService.getTotalEnabledFeatures());
        model.addAttribute("hasAnyFeature", menuService.hasAnyFeatureEnabled());
        model.addAttribute("resumoFuncionalidades", menuService.generateFeatureSummary());
        
        return "menu-dinamico";
    }
}