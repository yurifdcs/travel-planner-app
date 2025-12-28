package com.travel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

@Entity
@Table(name = "abastecimentos")
public class Abastecimento {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "viagem_id", nullable = false)
    private Viagem viagem;
    
    @NotNull(message = "Data do abastecimento é obrigatória")
    @Column(name = "data_abastecimento", nullable = false)
    private LocalDateTime dataAbastecimento;
    
    @Positive(message = "Litros deve ser positivo")
    @Column(nullable = false)
    private Double litros;
    
    @Positive(message = "Valor total deve ser positivo")
    @Column(name = "valor_total", nullable = false)
    private Double valorTotal;
    
    @Column(name = "preco_por_litro")
    private Double precoPorLitro;
    
    @Column(name = "quilometragem_atual")
    private Double quilometragemAtual;
    
    @Column(name = "quilometragem_anterior")
    private Double quilometragemAnterior;
    
    @Column(name = "distancia_percorrida")
    private Double distanciaPercorrida;
    
    @Column(name = "consumo_real")
    private Double consumoReal; // km/l
    
    private String local;
    
    private String observacoes;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_combustivel")
    private TipoCombustivel tipoCombustivel = TipoCombustivel.GASOLINA;
    
    // Constructors
    public Abastecimento() {
        this.dataAbastecimento = LocalDateTime.now();
    }
    
    public Abastecimento(Double litros, Double valorTotal, String local) {
        this();
        this.litros = litros;
        this.valorTotal = valorTotal;
        this.local = local;
        calcularPrecoPorLitro();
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
    
    public LocalDateTime getDataAbastecimento() {
        return dataAbastecimento;
    }
    
    public void setDataAbastecimento(LocalDateTime dataAbastecimento) {
        this.dataAbastecimento = dataAbastecimento;
    }
    
    public Double getLitros() {
        return litros;
    }
    
    public void setLitros(Double litros) {
        this.litros = litros;
        calcularPrecoPorLitro();
    }
    
    public Double getValorTotal() {
        return valorTotal;
    }
    
    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
        calcularPrecoPorLitro();
    }
    
    public Double getPrecoPorLitro() {
        return precoPorLitro;
    }
    
    public void setPrecoPorLitro(Double precoPorLitro) {
        this.precoPorLitro = precoPorLitro;
    }
    
    public Double getQuilometragemAtual() {
        return quilometragemAtual;
    }
    
    public void setQuilometragemAtual(Double quilometragemAtual) {
        this.quilometragemAtual = quilometragemAtual;
        calcularDistanciaPercorrida();
    }
    
    public Double getQuilometragemAnterior() {
        return quilometragemAnterior;
    }
    
    public void setQuilometragemAnterior(Double quilometragemAnterior) {
        this.quilometragemAnterior = quilometragemAnterior;
        calcularDistanciaPercorrida();
    }
    
    public Double getDistanciaPercorrida() {
        return distanciaPercorrida;
    }
    
    public void setDistanciaPercorrida(Double distanciaPercorrida) {
        this.distanciaPercorrida = distanciaPercorrida;
    }
    
    public Double getConsumoReal() {
        return consumoReal;
    }
    
    public void setConsumoReal(Double consumoReal) {
        this.consumoReal = consumoReal;
    }
    
    public String getLocal() {
        return local;
    }
    
    public void setLocal(String local) {
        this.local = local;
    }
    
    public String getObservacoes() {
        return observacoes;
    }
    
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
    public TipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }
    
    public void setTipoCombustivel(TipoCombustivel tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }
    
    // Utility methods
    private void calcularPrecoPorLitro() {
        if (litros != null && valorTotal != null && litros > 0) {
            this.precoPorLitro = valorTotal / litros;
        }
    }
    
    private void calcularDistanciaPercorrida() {
        if (quilometragemAtual != null && quilometragemAnterior != null) {
            this.distanciaPercorrida = quilometragemAtual - quilometragemAnterior;
            calcularConsumoReal();
        }
    }
    
    private void calcularConsumoReal() {
        if (distanciaPercorrida != null && litros != null && litros > 0) {
            this.consumoReal = distanciaPercorrida / litros;
        }
    }
    
    public enum TipoCombustivel {
        GASOLINA("Gasolina"),
        ETANOL("Etanol"),
        DIESEL("Diesel"),
        GNV("GNV");
        
        private final String descricao;
        
        TipoCombustivel(String descricao) {
            this.descricao = descricao;
        }
        
        public String getDescricao() {
            return descricao;
        }
    }
}