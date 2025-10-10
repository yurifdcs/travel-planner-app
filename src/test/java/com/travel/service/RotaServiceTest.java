package com.travel.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("RotaService Unit Tests")
class RotaServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private RotaService rotaService;

    @BeforeEach
    void setUp() {
        // Configuração específica se necessário
    }

    @Test
    @DisplayName("Deve calcular distância entre duas cidades")
    void shouldCalculateDistanceBetweenCities() {
        // Given
        String origem = "São Paulo/SP";
        String destino = "Rio de Janeiro/RJ";
        
        // Simular resposta da API de rotas (exemplo simplificado)
        String respostaApi = "{\"routes\":[{\"summary\":{\"totalDistance\":434000}}]}";
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(respostaApi);

        // When
        Double distancia = rotaService.calcularDistancia(origem, destino);

        // Then
        assertNotNull(distancia);
        assertEquals(434.0, distancia); // Convertido de metros para km
        verify(restTemplate).getForObject(anyString(), eq(String.class));
    }

    @Test
    @DisplayName("Deve calcular tempo de viagem entre duas cidades")
    void shouldCalculateTravelTimeBetweenCities() {
        // Given
        String origem = "São Paulo/SP";
        String destino = "Rio de Janeiro/RJ";
        
        // Simular resposta da API (tempo em segundos)
        String respostaApi = "{\"routes\":[{\"summary\":{\"totalTime\":19440}}]}"; // 5.4 horas
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(respostaApi);

        // When
        Double tempo = rotaService.calcularTempoViagem(origem, destino);

        // Then
        assertNotNull(tempo);
        assertEquals(5.4, tempo, 0.1); // Convertido de segundos para horas
        verify(restTemplate).getForObject(anyString(), eq(String.class));
    }

    @Test
    @DisplayName("Deve retornar null quando API falha no cálculo de distância")
    void shouldReturnNullWhenApiFailsForDistance() {
        // Given
        String origem = "Cidade Inexistente";
        String destino = "Outra Cidade Inexistente";
        
        when(restTemplate.getForObject(anyString(), eq(String.class)))
                .thenThrow(new RestClientException("API Error"));

        // When
        Double distancia = rotaService.calcularDistancia(origem, destino);

        // Then
        assertNull(distancia);
        verify(restTemplate).getForObject(anyString(), eq(String.class));
    }

    @Test
    @DisplayName("Deve retornar null quando API falha no cálculo de tempo")
    void shouldReturnNullWhenApiFailsForTime() {
        // Given
        String origem = "Cidade Inexistente";
        String destino = "Outra Cidade Inexistente";
        
        when(restTemplate.getForObject(anyString(), eq(String.class)))
                .thenThrow(new RestClientException("API Error"));

        // When
        Double tempo = rotaService.calcularTempoViagem(origem, destino);

        // Then
        assertNull(tempo);
        verify(restTemplate).getForObject(anyString(), eq(String.class));
    }

    @Test
    @DisplayName("Deve usar cache para evitar chamadas repetidas")
    void shouldUseCacheToAvoidRepeatedCalls() {
        // Given
        String origem = "São Paulo/SP";
        String destino = "Rio de Janeiro/RJ";
        String respostaApi = "{\"routes\":[{\"summary\":{\"totalDistance\":434000}}]}";
        
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(respostaApi);

        // When - Primeira chamada
        Double distancia1 = rotaService.calcularDistancia(origem, destino);
        
        // When - Segunda chamada (deveria usar cache)
        Double distancia2 = rotaService.calcularDistancia(origem, destino);

        // Then
        assertEquals(distancia1, distancia2);
        assertEquals(434.0, distancia1);
        
        // Verifica que a API foi chamada apenas uma vez (cache funcionando)
        verify(restTemplate, times(1)).getForObject(anyString(), eq(String.class));
    }

    @Test
    @DisplayName("Deve validar parâmetros de entrada")
    void shouldValidateInputParameters() {
        // When & Then - Origem null
        assertThrows(IllegalArgumentException.class, () -> {
            rotaService.calcularDistancia(null, "Rio de Janeiro/RJ");
        });

        // When & Then - Destino null
        assertThrows(IllegalArgumentException.class, () -> {
            rotaService.calcularDistancia("São Paulo/SP", null);
        });

        // When & Then - Origem vazia
        assertThrows(IllegalArgumentException.class, () -> {
            rotaService.calcularDistancia("", "Rio de Janeiro/RJ");
        });

        // When & Then - Destino vazio
        assertThrows(IllegalArgumentException.class, () -> {
            rotaService.calcularDistancia("São Paulo/SP", "");
        });
    }

    @Test
    @DisplayName("Deve normalizar nomes das cidades")
    void shouldNormalizeCityNames() {
        // Given
        String origemComEspacos = "  São Paulo / SP  ";
        String destinoMinusculo = "rio de janeiro/rj";
        String respostaApi = "{\"routes\":[{\"summary\":{\"totalDistance\":434000}}]}";
        
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(respostaApi);

        // When
        Double distancia = rotaService.calcularDistancia(origemComEspacos, destinoMinusculo);

        // Then
        assertNotNull(distancia);
        assertEquals(434.0, distancia);
        verify(restTemplate).getForObject(contains("São Paulo/SP"), eq(String.class));
    }

    @Test
    @DisplayName("Deve tratar resposta da API malformada")
    void shouldHandleMalformedApiResponse() {
        // Given
        String origem = "São Paulo/SP";
        String destino = "Rio de Janeiro/RJ";
        String respostaMalformada = "{\"invalid\":\"json\"}";
        
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(respostaMalformada);

        // When
        Double distancia = rotaService.calcularDistancia(origem, destino);

        // Then
        assertNull(distancia); // Deve retornar null para resposta inválida
        verify(restTemplate).getForObject(anyString(), eq(String.class));
    }

    @Test
    @DisplayName("Deve calcular rota com pontos intermediários")
    void shouldCalculateRouteWithWaypoints() {
        // Given
        String origem = "São Paulo/SP";
        String destino = "Rio de Janeiro/RJ";
        String[] pontosIntermediarios = {"Volta Redonda/RJ", "Resende/RJ"};
        String respostaApi = "{\"routes\":[{\"summary\":{\"totalDistance\":450000}}]}";
        
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(respostaApi);

        // When
        Double distancia = rotaService.calcularDistanciaComPontos(origem, destino, pontosIntermediarios);

        // Then
        assertNotNull(distancia);
        assertEquals(450.0, distancia); // Distância com pontos intermediários
        verify(restTemplate).getForObject(contains("waypoints"), eq(String.class));
    }

    @Test
    @DisplayName("Deve obter coordenadas geográficas de uma cidade")
    void shouldGetGeographicCoordinatesOfCity() {
        // Given
        String cidade = "São Paulo/SP";
        String respostaGeocode = "{\"results\":[{\"geometry\":{\"location\":{\"lat\":-23.5505,\"lng\":-46.6333}}}]}";
        
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(respostaGeocode);

        // When
        double[] coordenadas = rotaService.obterCoordenadas(cidade);

        // Then
        assertNotNull(coordenadas);
        assertEquals(2, coordenadas.length);
        assertEquals(-23.5505, coordenadas[0], 0.001); // latitude
        assertEquals(-46.6333, coordenadas[1], 0.001); // longitude
        verify(restTemplate).getForObject(anyString(), eq(String.class));
    }

    @Test
    @DisplayName("Deve retornar null para coordenadas quando cidade não encontrada")
    void shouldReturnNullCoordinatesWhenCityNotFound() {
        // Given
        String cidadeInexistente = "Cidade Inexistente";
        String respostaVazia = "{\"results\":[]}";
        
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(respostaVazia);

        // When
        double[] coordenadas = rotaService.obterCoordenadas(cidadeInexistente);

        // Then
        assertNull(coordenadas);
        verify(restTemplate).getForObject(anyString(), eq(String.class));
    }

    @Test
    @DisplayName("Deve calcular distância usando fórmula de Haversine")
    void shouldCalculateDistanceUsingHaversineFormula() {
        // Given - Coordenadas aproximadas de São Paulo e Rio de Janeiro
        double lat1 = -23.5505; // São Paulo
        double lon1 = -46.6333;
        double lat2 = -22.9068; // Rio de Janeiro
        double lon2 = -43.1729;

        // When
        Double distancia = rotaService.calcularDistanciaHaversine(lat1, lon1, lat2, lon2);

        // Then
        assertNotNull(distancia);
        assertTrue(distancia > 350 && distancia < 450); // Distância aproximada esperada
    }

    @Test
    @DisplayName("Deve estimar tempo baseado na distância e velocidade média")
    void shouldEstimateTimeBasedOnDistanceAndAverageSpeed() {
        // Given
        Double distanciaKm = 434.0;
        Double velocidadeMediaKmh = 80.0; // Velocidade média em rodovias

        // When
        Double tempoEstimado = rotaService.estimarTempoPorDistancia(distanciaKm, velocidadeMediaKmh);

        // Then
        assertNotNull(tempoEstimado);
        assertEquals(5.425, tempoEstimado, 0.01); // 434/80 = 5.425 horas
    }

    @Test
    @DisplayName("Deve verificar se rota existe entre duas cidades")
    void shouldCheckIfRouteExistsBetweenCities() {
        // Given
        String origem = "São Paulo/SP";
        String destino = "Rio de Janeiro/RJ";
        String respostaComRota = "{\"routes\":[{\"summary\":{\"totalDistance\":434000}}]}";
        
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(respostaComRota);

        // When
        boolean rotaExiste = rotaService.verificarSeRotaExiste(origem, destino);

        // Then
        assertTrue(rotaExiste);
        verify(restTemplate).getForObject(anyString(), eq(String.class));
    }

    @Test
    @DisplayName("Deve retornar false quando não existe rota")
    void shouldReturnFalseWhenRouteDoesNotExist() {
        // Given
        String origem = "São Paulo/SP";
        String destino = "Cidade Inexistente";
        String respostaSemRota = "{\"routes\":[]}";
        
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(respostaSemRota);

        // When
        boolean rotaExiste = rotaService.verificarSeRotaExiste(origem, destino);

        // Then
        assertFalse(rotaExiste);
        verify(restTemplate).getForObject(anyString(), eq(String.class));
    }
}