package com.travel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "checklist_items")
public class ChecklistItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "viagem_id", nullable = false)
    private Viagem viagem;
    
    @NotBlank(message = "Descrição do item é obrigatória")
    @Column(nullable = false)
    private String descricao;
    
    @Column(nullable = false)
    private Boolean concluido = false;
    
    @Enumerated(EnumType.STRING)
    private CategoriaChecklist categoria;
    
    @Enumerated(EnumType.STRING)
    private PrioridadeItem prioridade = PrioridadeItem.MEDIA;
    
    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao;
    
    @Column(name = "data_conclusao")
    private LocalDateTime dataConclusao;
    
    @Column(name = "ordem_item")
    private Integer ordemItem;
    
    private String observacoes;
    
    // Constructors
    public ChecklistItem() {
        this.dataCriacao = LocalDateTime.now();
    }
    
    public ChecklistItem(String descricao, CategoriaChecklist categoria) {
        this();
        this.descricao = descricao;
        this.categoria = categoria;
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
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public Boolean getConcluido() {
        return concluido;
    }
    
    public void setConcluido(Boolean concluido) {
        this.concluido = concluido;
        if (concluido && dataConclusao == null) {
            this.dataConclusao = LocalDateTime.now();
        } else if (!concluido) {
            this.dataConclusao = null;
        }
    }
    
    public CategoriaChecklist getCategoria() {
        return categoria;
    }
    
    public void setCategoria(CategoriaChecklist categoria) {
        this.categoria = categoria;
    }
    
    public PrioridadeItem getPrioridade() {
        return prioridade;
    }
    
    public void setPrioridade(PrioridadeItem prioridade) {
        this.prioridade = prioridade;
    }
    
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
    
    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    
    public LocalDateTime getDataConclusao() {
        return dataConclusao;
    }
    
    public void setDataConclusao(LocalDateTime dataConclusao) {
        this.dataConclusao = dataConclusao;
    }
    
    public Integer getOrdemItem() {
        return ordemItem;
    }
    
    public void setOrdemItem(Integer ordemItem) {
        this.ordemItem = ordemItem;
    }
    
    public String getObservacoes() {
        return observacoes;
    }
    
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
    public enum CategoriaChecklist {
        DOCUMENTOS("Documentos"),
        VEICULO("Veículo"),
        BAGAGEM("Bagagem"),
        EQUIPAMENTOS("Equipamentos"),
        EMERGENCIA("Emergência"),
        FINANCEIRO("Financeiro"),
        OUTROS("Outros");
        
        private final String descricao;
        
        CategoriaChecklist(String descricao) {
            this.descricao = descricao;
        }
        
        public String getDescricao() {
            return descricao;
        }
    }
    
    public enum PrioridadeItem {
        BAIXA("Baixa"),
        MEDIA("Média"),
        ALTA("Alta"),
        CRITICA("Crítica");
        
        private final String descricao;
        
        PrioridadeItem(String descricao) {
            this.descricao = descricao;
        }
        
        public String getDescricao() {
            return descricao;
        }
    }
}