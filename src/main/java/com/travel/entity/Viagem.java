package com.travel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "viagens")
public class Viagem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Origem é obrigatória")
    @Column(nullable = false)
    private String origem;
    
    @NotBlank(message = "Destino é obrigatório")
    @Column(nullable = false)
    private String destino;
    
    @Column(name = "distancia_km")
    private Double distanciaKm;
    
    @Column(name = "consumo_medio")
    @Positive(message = "Consumo médio deve ser positivo")
    private Double consumoMedio; // km/l
    
    @Column(name = "preco_combustivel")
    @Positive(message = "Preço do combustível deve ser positivo")
    private Double precoCombustivel; // R$/litro
    
    @Column(name = "custo_estimado")
    private Double custoEstimado;
    
    @Column(name = "tempo_estimado_horas")
    private Double tempoEstimadoHoras;
    
    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao;
    
    @Column(name = "data_inicio")
    private LocalDateTime dataInicio;
    
    @Column(name = "data_fim")
    private LocalDateTime dataFim;
    
    @Enumerated(EnumType.STRING)
    private StatusViagem status = StatusViagem.PLANEJAMENTO;
    
    @OneToMany(mappedBy = "viagem", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Parada> paradas = new ArrayList<>();
    
    @OneToMany(mappedBy = "viagem", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Abastecimento> abastecimentos = new ArrayList<>();
    
    @OneToMany(mappedBy = "viagem", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ChecklistItem> checklist = new ArrayList<>();
    
    @OneToMany(mappedBy = "viagem", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DiarioDeBordo> diarios = new ArrayList<>();
    
    // Constructors
    public Viagem() {
        this.dataCriacao = LocalDateTime.now();
    }
    
    public Viagem(String origem, String destino, Double consumoMedio, Double precoCombustivel) {
        this();
        this.origem = origem;
        this.destino = destino;
        this.consumoMedio = consumoMedio;
        this.precoCombustivel = precoCombustivel;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getOrigem() {
        return origem;
    }
    
    public void setOrigem(String origem) {
        this.origem = origem;
    }
    
    public String getDestino() {
        return destino;
    }
    
    public void setDestino(String destino) {
        this.destino = destino;
    }
    
    public Double getDistanciaKm() {
        return distanciaKm;
    }
    
    public void setDistanciaKm(Double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }
    
    public Double getConsumoMedio() {
        return consumoMedio;
    }
    
    public void setConsumoMedio(Double consumoMedio) {
        this.consumoMedio = consumoMedio;
    }
    
    public Double getPrecoCombustivel() {
        return precoCombustivel;
    }
    
    public void setPrecoCombustivel(Double precoCombustivel) {
        this.precoCombustivel = precoCombustivel;
    }
    
    public Double getCustoEstimado() {
        return custoEstimado;
    }
    
    public void setCustoEstimado(Double custoEstimado) {
        this.custoEstimado = custoEstimado;
    }
    
    public Double getTempoEstimadoHoras() {
        return tempoEstimadoHoras;
    }
    
    public void setTempoEstimadoHoras(Double tempoEstimadoHoras) {
        this.tempoEstimadoHoras = tempoEstimadoHoras;
    }
    
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
    
    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    
    public LocalDateTime getDataInicio() {
        return dataInicio;
    }
    
    public void setDataInicio(LocalDateTime dataInicio) {
        this.dataInicio = dataInicio;
    }
    
    public LocalDateTime getDataFim() {
        return dataFim;
    }
    
    public void setDataFim(LocalDateTime dataFim) {
        this.dataFim = dataFim;
    }
    
    public StatusViagem getStatus() {
        return status;
    }
    
    public void setStatus(StatusViagem status) {
        this.status = status;
    }
    
    public List<Parada> getParadas() {
        return paradas;
    }
    
    public void setParadas(List<Parada> paradas) {
        this.paradas = paradas;
    }
    
    public List<Abastecimento> getAbastecimentos() {
        return abastecimentos;
    }
    
    public void setAbastecimentos(List<Abastecimento> abastecimentos) {
        this.abastecimentos = abastecimentos;
    }
    
    public List<ChecklistItem> getChecklist() {
        return checklist;
    }
    
    public void setChecklist(List<ChecklistItem> checklist) {
        this.checklist = checklist;
    }
    
    public List<DiarioDeBordo> getDiarios() {
        return diarios;
    }
    
    public void setDiarios(List<DiarioDeBordo> diarios) {
        this.diarios = diarios;
    }
    
    // Utility methods
    public void calcularCustoEstimado() {
        if (distanciaKm != null && consumoMedio != null && precoCombustivel != null) {
            double litrosNecessarios = distanciaKm / consumoMedio;
            this.custoEstimado = litrosNecessarios * precoCombustivel;
        }
    }
    
    public enum StatusViagem {
        PLANEJAMENTO, EM_ANDAMENTO, CONCLUIDA, CANCELADA
    }
}