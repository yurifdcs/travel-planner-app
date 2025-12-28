package com.travel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "diario_bordo")
public class DiarioDeBordo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "viagem_id", nullable = false)
    private Viagem viagem;
    
    @NotNull(message = "Data/hora é obrigatória")
    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;
    
    @Column(name = "cidade_atual")
    private String cidadeAtual;
    
    private Double quilometragem;
    
    @Column(columnDefinition = "TEXT")
    private String observacoes;
    
    @Column(name = "condicao_clima")
    private String condicaoClima;
    
    @Column(name = "condicao_estrada")
    private String condicaoEstrada;
    
    private Double latitude;
    
    private Double longitude;
    
    @Column(name = "velocidade_media")
    private Double velocidadeMedia;
    
    @Column(name = "tempo_viagem_horas")
    private Double tempoViagemHoras;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_entrada")
    private TipoEntrada tipoEntrada = TipoEntrada.MANUAL;
    
    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao;
    
    // Constructors
    public DiarioDeBordo() {
        this.dataCriacao = LocalDateTime.now();
    }
    
    public DiarioDeBordo(String cidadeAtual, String observacoes) {
        this();
        this.dataHora = LocalDateTime.now();
        this.cidadeAtual = cidadeAtual;
        this.observacoes = observacoes;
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
    
    public LocalDateTime getDataHora() {
        return dataHora;
    }
    
    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
    
    public String getCidadeAtual() {
        return cidadeAtual;
    }
    
    public void setCidadeAtual(String cidadeAtual) {
        this.cidadeAtual = cidadeAtual;
    }
    
    public Double getQuilometragem() {
        return quilometragem;
    }
    
    public void setQuilometragem(Double quilometragem) {
        this.quilometragem = quilometragem;
    }
    
    public String getObservacoes() {
        return observacoes;
    }
    
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
    public String getCondicaoClima() {
        return condicaoClima;
    }
    
    public void setCondicaoClima(String condicaoClima) {
        this.condicaoClima = condicaoClima;
    }
    
    public String getCondicaoEstrada() {
        return condicaoEstrada;
    }
    
    public void setCondicaoEstrada(String condicaoEstrada) {
        this.condicaoEstrada = condicaoEstrada;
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
    
    public Double getVelocidadeMedia() {
        return velocidadeMedia;
    }
    
    public void setVelocidadeMedia(Double velocidadeMedia) {
        this.velocidadeMedia = velocidadeMedia;
    }
    
    public Double getTempoViagemHoras() {
        return tempoViagemHoras;
    }
    
    public void setTempoViagemHoras(Double tempoViagemHoras) {
        this.tempoViagemHoras = tempoViagemHoras;
    }
    
    public TipoEntrada getTipoEntrada() {
        return tipoEntrada;
    }
    
    public void setTipoEntrada(TipoEntrada tipoEntrada) {
        this.tipoEntrada = tipoEntrada;
    }
    
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
    
    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    
    public enum TipoEntrada {
        MANUAL("Manual"),
        AUTOMATICA("Automática"),
        GPS("GPS");
        
        private final String descricao;
        
        TipoEntrada(String descricao) {
            this.descricao = descricao;
        }
        
        public String getDescricao() {
            return descricao;
        }
    }
}