package com.nicollas.rpa.orchestrator.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "executions")
public class Execution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "automation_id", nullable = false)
    private Automation automation;

    @Column(nullable = false)
    private LocalDateTime dataHoraInicio;

    @Column(name = "data_hora_fim")
    private LocalDateTime dataHoraFim;

    @Column(name = "tempo_execucao_segundos", precision = 19, 2)
    private Double tempoExecucaoSegundos;

    @Column(columnDefinition = "TEXT")
    private String erro;

    @Column(nullable = false)
    private String status; // PENDING, EXECUTANDO, SUCESSO, FALHA

    // Getters and Setters

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Automation getAutomation() { return automation; }

    public void setAutomation(Automation automation) { this.automation = automation; }

    public LocalDateTime getDataHoraInicio() { return dataHoraInicio; }

    public void setDataHoraInicio(LocalDateTime dataHoraInicio) { this.dataHoraInicio = dataHoraInicio; }

    public LocalDateTime getDataHoraFim() { return dataHoraFim; }

    public void setDataHoraFim(LocalDateTime dataHoraFim) { this.dataHoraFim = dataHoraFim; }

    public Double getTempoExecucaoSegundos() { return tempoExecucaoSegundos; }

    public void setTempoExecucaoSegundos(Double tempoExecucaoSegundos) { this.tempoExecucaoSegundos = tempoExecucaoSegundos; }

    public String getErro() { return erro; }

    public void setErro(String erro) { this.erro = erro; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    // Helper methods

    public boolean isSuccess() {
        return "SUCESSO".equals(status);
    }

    public boolean isFailed() {
        return "FALHA".equals(status);
    }

    public boolean isInProgress() {
        return "EXECUTANDO".equals(status) || "PENDING".equals(status);
    }

    public Double getDurationMinutes() {
        if (dataHoraInicio != null && dataHoraFim != null) {
            long minutes = java.time.Duration.between(dataHoraInicio, dataHoraFim).toMinutes();
            return minutes.doubleValue();
        }
        return tempoExecucaoSegundos != null ? tempoExecucaoSegundos / 60.0 : null;
    }
}