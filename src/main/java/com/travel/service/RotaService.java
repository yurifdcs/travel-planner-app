package com.travel.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class RotaService {
    
    // Simulação de dados de distância entre cidades (em uma implementação real, usaria API externa)
    private Map<String, Double> distancias = new HashMap<>();
    private Map<String, Double> tempos = new HashMap<>();
    
    public RotaService() {
        // Inicializar algumas rotas populares como exemplo
        inicializarRotasExemplo();
    }
    
    public Double calcularDistancia(String origem, String destino) {
        String chave = criarChaveRota(origem, destino);
        
        // Tentar buscar na base de dados simulada
        Double distancia = distancias.get(chave);
        if (distancia != null) {
            return distancia;
        }
        
        // Se não encontrou, fazer cálculo estimado baseado em coordenadas (simplificado)
        return calcularDistanciaEstimada(origem, destino);
    }
    
    public Double calcularTempoViagem(String origem, String destino) {
        String chave = criarChaveRota(origem, destino);
        
        Double tempo = tempos.get(chave);
        if (tempo != null) {
            return tempo;
        }
        
        // Calcular tempo baseado na distância (velocidade média de 80 km/h)
        Double distancia = calcularDistancia(origem, destino);
        return distancia / 80.0; // velocidade média em rodovias
    }
    
    public Double calcularCustoCombustivel(Double distancia, Double consumo, Double precoCombustivel) {
        if (distancia == null || consumo == null || precoCombustivel == null) {
            return 0.0;
        }
        
        double litrosNecessarios = distancia / consumo;
        return litrosNecessarios * precoCombustivel;
    }
    
    private String criarChaveRota(String origem, String destino) {
        // Normalizar nomes das cidades
        String origemNorm = normalizarCidade(origem);
        String destinoNorm = normalizarCidade(destino);
        
        // Criar chave consistente (ordem alfabética)
        if (origemNorm.compareTo(destinoNorm) <= 0) {
            return origemNorm + "-" + destinoNorm;
        } else {
            return destinoNorm + "-" + origemNorm;
        }
    }
    
    private String normalizarCidade(String cidade) {
        return cidade.toLowerCase()
                .replace("são paulo", "sao paulo")
                .replace("rio de janeiro", "rio")
                .trim();
    }
    
    private Double calcularDistanciaEstimada(String origem, String destino) {
        // Implementação simplificada - em uma aplicação real, usaria:
        // - Google Maps Distance Matrix API
        // - OpenRouteService API
        // - Here API
        // - etc.
        
        // Por enquanto, retorna uma estimativa baseada no nome das cidades
        Map<String, Double[]> coordenadas = getCoordenadas();
        
        Double[] coordOrigem = coordenadas.get(normalizarCidade(origem));
        Double[] coordDestino = coordenadas.get(normalizarCidade(destino));
        
        if (coordOrigem != null && coordDestino != null) {
            return calcularDistanciaHaversine(
                coordOrigem[0], coordOrigem[1],
                coordDestino[0], coordDestino[1]
            );
        }
        
        // Distância padrão se não encontrar coordenadas
        return 500.0;
    }
    
    private Double calcularDistanciaHaversine(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Raio da Terra em km
        
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        
        return R * c; // Distância em km
    }
    
    private Map<String, Double[]> getCoordenadas() {
        Map<String, Double[]> coords = new HashMap<>();
        // Coordenadas aproximadas de algumas cidades brasileiras
        coords.put("sao paulo", new Double[]{-23.5505, -46.6333});
        coords.put("rio", new Double[]{-22.9068, -43.1729});
        coords.put("fortaleza", new Double[]{-3.7172, -38.5433});
        coords.put("brasilia", new Double[]{-15.7801, -47.9292});
        coords.put("salvador", new Double[]{-12.9714, -38.5014});
        coords.put("belo horizonte", new Double[]{-19.9167, -43.9345});
        coords.put("porto alegre", new Double[]{-30.0346, -51.2177});
        coords.put("recife", new Double[]{-8.0476, -34.8770});
        coords.put("goiania", new Double[]{-16.6869, -49.2648});
        coords.put("curitiba", new Double[]{-25.4244, -49.2654});
        
        return coords;
    }
    
    private void inicializarRotasExemplo() {
        // Algumas rotas populares pré-calculadas
        distancias.put("sao paulo-rio", 434.0);
        tempos.put("sao paulo-rio", 5.5);
        
        distancias.put("sao paulo-fortaleza", 3135.0);
        tempos.put("sao paulo-fortaleza", 39.0);
        
        distancias.put("sao paulo-brasilia", 1148.0);
        tempos.put("sao paulo-brasilia", 14.0);
        
        distancias.put("rio-salvador", 1649.0);
        tempos.put("rio-salvador", 20.5);
        
        distancias.put("sao paulo-belo horizonte", 586.0);
        tempos.put("sao paulo-belo horizonte", 7.3);
        
        distancias.put("sao paulo-porto alegre", 1109.0);
        tempos.put("sao paulo-porto alegre", 13.8);
    }
}