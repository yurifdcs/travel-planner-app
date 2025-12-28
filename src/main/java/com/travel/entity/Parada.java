package com.travel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "paradas")
public class Parada {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "viagem_id", nullable = false)
    private Viagem viagem;
    
    @NotBlank(message = "Nome da parada é obrigatório")
    @Column(nullable = false)
    private String nome;
    
    private String endereco;
    
    private Double latitude;
    
    private Double longitude;
    
    @Enumerated(EnumType.STRING)
    private TipoParada tipo;
    
    private String observacoes;
    
    @Column(name = "ordem_parada")
    private Integer ordemParada;
    
    @Column(name = "data_planejada")
    private LocalDateTime dataPlanejada;
    
    @Column(name = "data_chegada")
    private LocalDateTime dataChegada;
    
    @Column(name = "data_saida")
    private LocalDateTime dataSaida;
    
    @Column(name = "tempo_permanencia_minutos")
    private Integer tempoPermanenciaMinutos;
    
    @Column(name = "distancia_origem_km")
    private Double distanciaOrigemKm;
    
    // Constructors
    public Parada() {}
    
    public Parada(String nome, TipoParada tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Viagem getViagem() {
        return viagem;
    }
    
    public void setViagem(Viagem viagem) {
        this.viagem = viagem;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getEndereco() {
        return endereco;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
    public Double getLatitude() {
        return latitude;
    }
    
    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }
    
    public Double getLongitude() {
        return longitude;
    }
    
    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }
    
    public TipoParada getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoParada tipo) {
        this.tipo = tipo;
    }
    
    public String getObservacoes() {
        return observacoes;
    }
    
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
    public Integer getOrdemParada() {
        return ordemParada;
    }
    
    public void setOrdemParada(Integer ordemParada) {
        this.ordemParada = ordemParada;
    }
    
    public LocalDateTime getDataPlanejada() {
        return dataPlanejada;
    }
    
    public void setDataPlanejada(LocalDateTime dataPlanejada) {
        this.dataPlanejada = dataPlanejada;
    }
    
    public LocalDateTime getDataChegada() {
        return dataChegada;
    }
    
    public void setDataChegada(LocalDateTime dataChegada) {
        this.dataChegada = dataChegada;
    }
    
    public LocalDateTime getDataSaida() {
        return dataSaida;
    }
    
    public void setDataSaida(LocalDateTime dataSaida) {
        this.dataSaida = dataSaida;
    }
    
    public Integer getTempoPermanenciaMinutos() {
        return tempoPermanenciaMinutos;
    }
    
    public void setTempoPermanenciaMinutos(Integer tempoPermanenciaMinutos) {
        this.tempoPermanenciaMinutos = tempoPermanenciaMinutos;
    }
    
    public Double getDistanciaOrigemKm() {
        return distanciaOrigemKm;
    }
    
    public void setDistanciaOrigemKm(Double distanciaOrigemKm) {
        this.distanciaOrigemKm = distanciaOrigemKm;
    }
    
    public enum TipoParada {
        POSTO_COMBUSTIVEL("Posto de Combustível"),
        HOTEL("Hotel"),
        RESTAURANTE("Restaurante"),
        ATRACAO_TURISTICA("Atração Turística"),
        DESCANSO("Descanso"),
        OUTROS("Outros");
        
        private final String descricao;
        
        TipoParada(String descricao) {
            this.descricao = descricao;
        }
        
        public String getDescricao() {
            return descricao;
        }
    }
}