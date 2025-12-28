package com.travel.controller;

import com.travel.service.MenuDeFuncionalidadesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Controller para gerenciar o Menu de Funcionalidades
 * Fornece endpoints para verificar estado das funcionalidades
 */
@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private MenuDeFuncionalidadesService menuService;

    /**
     * Retorna o estado completo do menu de funcionalidades
     */
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getMenuStatus() {
        Map<String, Object> menuStatus = new HashMap<>();
        
        // Funcionalidades principais
        Map<String, Boolean> principais = new HashMap<>();
        principais.put("detalhesViagem", menuService.shouldShowDetalhesViagem());
        principais.put("rotaEMapa", menuService.shouldShowRotaEMapa());
        principais.put("checklist", menuService.shouldShowChecklist());
        principais.put("diarioBordo", menuService.shouldShowDiarioBordo());
        principais.put("custos", menuService.shouldShowCustos());
        principais.put("funcionalidadesExtras", menuService.shouldShowFuncionalidadesExtras());
        
        // Sub-funcionalidades
        Map<String, Object> subFuncionalidades = new HashMap<>();
        
        // Detalhes da Viagem
        if (menuService.shouldShowDetalhesViagem()) {
            Map<String, Boolean> detalhes = new HashMap<>();
            detalhes.put("informacoesBasicas", menuService.shouldShowInformacoesBasicas());
            detalhes.put("dadosVeiculo", menuService.shouldShowDadosVeiculo());
            detalhes.put("estimativasCusto", menuService.shouldShowEstimativasCusto());
            subFuncionalidades.put("detalhes", detalhes);
        }
        
        // Rota e Mapa
        if (menuService.shouldShowRotaEMapa()) {
            Map<String, Boolean> rota = new HashMap<>();
            rota.put("calculoRota", menuService.shouldShowCalculoRota());
            rota.put("otimizacaoRota", menuService.shouldShowOtimizacaoRota());
            rota.put("mapasExternos", menuService.shouldShowMapasExternos());
            rota.put("paradasPlanejadas", menuService.shouldShowParadasPlanejadas());
            subFuncionalidades.put("rota", rota);
        }
        
        // Checklist
        if (menuService.shouldShowChecklist()) {
            Map<String, Boolean> checklist = new HashMap<>();
            checklist.put("tarefasPreparacao", menuService.shouldShowTarefasPreparacao());
            checklist.put("documentosNecessarios", menuService.shouldShowDocumentosNecessarios());
            checklist.put("equipamentos", menuService.shouldShowEquipamentos());
            checklist.put("financeiro", menuService.shouldShowFinanceiro());
            subFuncionalidades.put("checklist", checklist);
        }
        
        // Diário de Bordo
        if (menuService.shouldShowDiarioBordo()) {
            Map<String, Boolean> diario = new HashMap<>();
            diario.put("registrosViagem", menuService.shouldShowRegistrosViagem());
            diario.put("condicaoEstrada", menuService.shouldShowCondicaoEstrada());
            diario.put("condicaoClima", menuService.shouldShowCondicaoClima());
            diario.put("localizacaoGPS", menuService.shouldShowLocalizacaoGPS());
            subFuncionalidades.put("diario", diario);
        }
        
        // Custos
        if (menuService.shouldShowCustos()) {
            Map<String, Boolean> custos = new HashMap<>();
            custos.put("abastecimentos", menuService.shouldShowAbastecimentos());
            custos.put("controleGastos", menuService.shouldShowControleGastos());
            custos.put("relatorioFinanceiro", menuService.shouldShowRelatorioFinanceiro());
            custos.put("exportacaoDados", menuService.shouldShowExportacaoDados());
            subFuncionalidades.put("custos", custos);
        }
        
        // Funcionalidades Extras
        if (menuService.shouldShowFuncionalidadesExtras()) {
            Map<String, Boolean> extras = new HashMap<>();
            extras.put("dashboard", menuService.shouldShowDashboard());
            extras.put("estatisticas", menuService.shouldShowEstatisticas());
            extras.put("graficos", menuService.shouldShowGraficos());
            extras.put("notificacoes", menuService.shouldShowNotificacoes());
            subFuncionalidades.put("extras", extras);
        }
        
        menuStatus.put("principais", principais);
        menuStatus.put("subFuncionalidades", subFuncionalidades);
        menuStatus.put("totalHabilitadas", menuService.getTotalEnabledFeatures());
        menuStatus.put("temAlgumaHabilitada", menuService.hasAnyFeatureEnabled());
        
        return ResponseEntity.ok(menuStatus);
    }

    /**
     * Verifica se uma funcionalidade específica está habilitada
     */
    @GetMapping("/funcionalidade/{nome}")
    public ResponseEntity<Map<String, Boolean>> checkFuncionalidade(@PathVariable String nome) {
        Map<String, Boolean> status = new HashMap<>();
        
        switch (nome.toLowerCase()) {
            case "detalhes":
            case "detalhes-viagem":
                status.put("habilitada", menuService.shouldShowDetalhesViagem());
                status.put("completamenteHabilitada", menuService.isFeatureCompletelyEnabled("detalhes"));
                break;
            case "rota":
            case "rota-e-mapa":
                status.put("habilitada", menuService.shouldShowRotaEMapa());
                status.put("completamenteHabilitada", menuService.isFeatureCompletelyEnabled("rota"));
                break;
            case "checklist":
                status.put("habilitada", menuService.shouldShowChecklist());
                status.put("completamenteHabilitada", menuService.isFeatureCompletelyEnabled("checklist"));
                break;
            case "diario":
            case "diario-bordo":
                status.put("habilitada", menuService.shouldShowDiarioBordo());
                status.put("completamenteHabilitada", menuService.isFeatureCompletelyEnabled("diario"));
                break;
            case "custos":
                status.put("habilitada", menuService.shouldShowCustos());
                status.put("completamenteHabilitada", menuService.isFeatureCompletelyEnabled("custos"));
                break;
            case "extras":
            case "funcionalidades-extras":
                status.put("habilitada", menuService.shouldShowFuncionalidadesExtras());
                status.put("completamenteHabilitada", false); // Extras não tem validação completa
                break;
            default:
                Map<String, Boolean> errorMap = new HashMap<>();
                errorMap.put("erro", true);
                return ResponseEntity.badRequest().body(errorMap);
        }
        
        return ResponseEntity.ok(status);
    }

    /**
     * Retorna o resumo das funcionalidades habilitadas
     */
    @GetMapping("/resumo")
    public ResponseEntity<Map<String, String>> getResumo() {
        Map<String, String> response = new HashMap<>();
        response.put("resumo", menuService.generateFeatureSummary());
        return ResponseEntity.ok(response);
    }

    /**
     * Verifica se os testes de uma funcionalidade devem ser executados
     */
    @GetMapping("/testes/{funcionalidade}")
    public ResponseEntity<Map<String, Boolean>> checkTestes(@PathVariable String funcionalidade) {
        Map<String, Boolean> status = new HashMap<>();
        status.put("deveExecutarTestes", menuService.shouldRunTestsFor(funcionalidade));
        status.put("todosTestesHabilitados", menuService.areAllTestsEnabledFor(funcionalidade));
        return ResponseEntity.ok(status);
    }

    /**
     * Endpoint para o frontend obter a estrutura do menu
     */
    @GetMapping("/estrutura")
    public ResponseEntity<Map<String, Object>> getEstruturaMenu() {
        Map<String, Object> estrutura = new HashMap<>();
        
        // Menu principal
        Map<String, Object> menuPrincipal = new HashMap<>();
        
        if (menuService.shouldShowDetalhesViagem()) {
            Map<String, Object> detalhes = new HashMap<>();
            detalhes.put("titulo", "Detalhes da Viagem");
            detalhes.put("icone", "fas fa-info-circle");
            detalhes.put("rota", "/detalhes");
            
            Map<String, Object> subMenus = new HashMap<>();
            if (menuService.shouldShowInformacoesBasicas()) {
                subMenus.put("informacoes", Map.of("titulo", "Informações Básicas", "rota", "/detalhes/informacoes"));
            }
            if (menuService.shouldShowDadosVeiculo()) {
                subMenus.put("veiculo", Map.of("titulo", "Dados do Veículo", "rota", "/detalhes/veiculo"));
            }
            if (menuService.shouldShowEstimativasCusto()) {
                subMenus.put("estimativas", Map.of("titulo", "Estimativas de Custo", "rota", "/detalhes/estimativas"));
            }
            detalhes.put("subMenus", subMenus);
            menuPrincipal.put("detalhes", detalhes);
        }
        
        if (menuService.shouldShowRotaEMapa()) {
            Map<String, Object> rota = new HashMap<>();
            rota.put("titulo", "Rota e Mapa");
            rota.put("icone", "fas fa-route");
            rota.put("rota", "/rota");
            
            Map<String, Object> subMenus = new HashMap<>();
            if (menuService.shouldShowCalculoRota()) {
                subMenus.put("calculo", Map.of("titulo", "Cálculo de Rota", "rota", "/rota/calculo"));
            }
            if (menuService.shouldShowOtimizacaoRota()) {
                subMenus.put("otimizacao", Map.of("titulo", "Otimização", "rota", "/rota/otimizacao"));
            }
            if (menuService.shouldShowMapasExternos()) {
                subMenus.put("mapas", Map.of("titulo", "Mapas Externos", "rota", "/rota/mapas"));
            }
            if (menuService.shouldShowParadasPlanejadas()) {
                subMenus.put("paradas", Map.of("titulo", "Paradas Planejadas", "rota", "/rota/paradas"));
            }
            rota.put("subMenus", subMenus);
            menuPrincipal.put("rota", rota);
        }
        
        if (menuService.shouldShowChecklist()) {
            Map<String, Object> checklist = new HashMap<>();
            checklist.put("titulo", "Checklist");
            checklist.put("icone", "fas fa-tasks");
            checklist.put("rota", "/checklist");
            
            Map<String, Object> subMenus = new HashMap<>();
            if (menuService.shouldShowTarefasPreparacao()) {
                subMenus.put("tarefas", Map.of("titulo", "Tarefas de Preparação", "rota", "/checklist/tarefas"));
            }
            if (menuService.shouldShowDocumentosNecessarios()) {
                subMenus.put("documentos", Map.of("titulo", "Documentos", "rota", "/checklist/documentos"));
            }
            if (menuService.shouldShowEquipamentos()) {
                subMenus.put("equipamentos", Map.of("titulo", "Equipamentos", "rota", "/checklist/equipamentos"));
            }
            if (menuService.shouldShowFinanceiro()) {
                subMenus.put("financeiro", Map.of("titulo", "Financeiro", "rota", "/checklist/financeiro"));
            }
            checklist.put("subMenus", subMenus);
            menuPrincipal.put("checklist", checklist);
        }
        
        if (menuService.shouldShowDiarioBordo()) {
            Map<String, Object> diario = new HashMap<>();
            diario.put("titulo", "Diário de Bordo");
            diario.put("icone", "fas fa-book");
            diario.put("rota", "/diario");
            
            Map<String, Object> subMenus = new HashMap<>();
            if (menuService.shouldShowRegistrosViagem()) {
                subMenus.put("registros", Map.of("titulo", "Registros", "rota", "/diario/registros"));
            }
            if (menuService.shouldShowCondicaoEstrada()) {
                subMenus.put("estrada", Map.of("titulo", "Condição da Estrada", "rota", "/diario/estrada"));
            }
            if (menuService.shouldShowCondicaoClima()) {
                subMenus.put("clima", Map.of("titulo", "Condição do Clima", "rota", "/diario/clima"));
            }
            if (menuService.shouldShowLocalizacaoGPS()) {
                subMenus.put("gps", Map.of("titulo", "Localização GPS", "rota", "/diario/gps"));
            }
            diario.put("subMenus", subMenus);
            menuPrincipal.put("diario", diario);
        }
        
        if (menuService.shouldShowCustos()) {
            Map<String, Object> custos = new HashMap<>();
            custos.put("titulo", "Custos");
            custos.put("icone", "fas fa-dollar-sign");
            custos.put("rota", "/custos");
            
            Map<String, Object> subMenus = new HashMap<>();
            if (menuService.shouldShowAbastecimentos()) {
                subMenus.put("abastecimentos", Map.of("titulo", "Abastecimentos", "rota", "/custos/abastecimentos"));
            }
            if (menuService.shouldShowControleGastos()) {
                subMenus.put("gastos", Map.of("titulo", "Controle de Gastos", "rota", "/custos/gastos"));
            }
            if (menuService.shouldShowRelatorioFinanceiro()) {
                subMenus.put("relatorio", Map.of("titulo", "Relatório Financeiro", "rota", "/custos/relatorio"));
            }
            if (menuService.shouldShowExportacaoDados()) {
                subMenus.put("exportacao", Map.of("titulo", "Exportação", "rota", "/custos/exportacao"));
            }
            custos.put("subMenus", subMenus);
            menuPrincipal.put("custos", custos);
        }
        
        if (menuService.shouldShowFuncionalidadesExtras()) {
            Map<String, Object> extras = new HashMap<>();
            extras.put("titulo", "Funcionalidades Extras");
            extras.put("icone", "fas fa-plus-circle");
            extras.put("rota", "/extras");
            
            Map<String, Object> subMenus = new HashMap<>();
            if (menuService.shouldShowDashboard()) {
                subMenus.put("dashboard", Map.of("titulo", "Dashboard", "rota", "/extras/dashboard"));
            }
            if (menuService.shouldShowEstatisticas()) {
                subMenus.put("estatisticas", Map.of("titulo", "Estatísticas", "rota", "/extras/estatisticas"));
            }
            if (menuService.shouldShowGraficos()) {
                subMenus.put("graficos", Map.of("titulo", "Gráficos", "rota", "/extras/graficos"));
            }
            if (menuService.shouldShowNotificacoes()) {
                subMenus.put("notificacoes", Map.of("titulo", "Notificações", "rota", "/extras/notificacoes"));
            }
            extras.put("subMenus", subMenus);
            menuPrincipal.put("extras", extras);
        }
        
        estrutura.put("menu", menuPrincipal);
        estrutura.put("totalItens", menuService.getTotalEnabledFeatures());
        
        return ResponseEntity.ok(estrutura);
    }
}