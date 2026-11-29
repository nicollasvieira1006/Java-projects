package com.nicollas.rpa.orchestrator.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Entity
@Table(name = "automations")
public class Automation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 500)
    private String descricao;

    @Column(length = 50)
    private String tipo; // LOGIN, EXTRACTION, VALIDATION, etc.

    @Column(length = 200)
    private String scriptPath;

    @Column(nullable = false)
    private String status; // ATIVO, INATIVO, ERRO

    @Column(name = "tempo_economizado_minutos", precision = 19, 2)
    private Double tempoEconomizadoMinutos;

    @Column(name = "ultima_execucao")
    private LocalDateTime ultimaExecucao;

    @Column(name = "total_de_execucoes")
    private Integer totalDeExecucoes;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Getters and Setters

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }

    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }

    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getTipo() { return tipo; }

    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getScriptPath() { return scriptPath; }

    public void setScriptPath(String scriptPath) { this.scriptPath = scriptPath; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public Double getTempoEconomizadoMinutos() { return tempoEconomizadoMinutos; }

    public void setTempoEconomizadoMinutos(Double tempoEconomizadoMinutos) { this.tempoEconomizadoMinutos = tempoEconomizadoMinutos; }

    public LocalDateTime getUltimaExecucao() { return ultimaExecucao; }

    public void setUltimaExecucao(LocalDateTime ultimaExecucao) { this.ultimaExecucao = ultimaExecucao; }

    public Integer getTotalDeExecucoes() { return totalDeExecucoes; }

    public void setTotalDeExecucoes(Integer totalDeExecucoes) { this.totalDeExecucoes = totalDeExecucoes; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // Helper methods

    public boolean isAtivo() {
        return "ATIVO".equals(status);
    }

    public boolean isInativo() {
        return "INATIVO".equals(status);
    }

    public void marcarComoExecutando() {
        this.status = "EXECUTANDO";
    }

    public void marcarComoSucesso(Long tempoSegundos) {
        this.status = "SUCESSO";
        this.ultimaExecucao = LocalDateTime.now();
        this.totalDeExecucoes = (this.totalDeExecucoes != null ? this.totalDeExecucoes : 0) + 1;
        if (tempoSegundos != null) {
            Double minutos = tempoSegundos / 60.0;
            this.tempoEconomizadoMinutos = this.tempoEconomizadoMinutos == null ? minutos : this.tempoEconomizadoMinutos + minutos;
        }
    }

    public void marcarComoFalha(String erro) {
        this.status = "FALHA";
        this.ultimaExecucao = LocalDateTime.now();
        this.totalDeExecucoes = (this.totalDeExecucoes != null ? this.totalDeExecucoes : 0) + 1;
    }
}