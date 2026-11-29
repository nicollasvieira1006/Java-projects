package com.nicollas.rpa.orchestrator.model;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.Optional;

@Data
public class AutomationDTO {

    private Long id;
    private String nome;
    private String descricao;
    private String tipo;
    private String scriptPath;
    private String status;
    private Double tempoEconomizadoMinutos;
    private Optional<LocalDateTime> ultimaExecucao;
    private Integer totalDeExecucoes;

    // Converter de entidade DTO
    public static AutomationDTO fromEntity(Automation automation) {
        AutomationDTO dto = new AutomationDTO();
        dto.setId(automation.getId());
        dto.setNome(automation.getNome());
        dto.setDescricao(automation.getDescricao());
        dto.setTipo(automation.getTipo());
        dto.setScriptPath(automation.getScriptPath());
        dto.setStatus(automation.getStatus());
        dto.setTempoEconomizadoMinutos(automation.getTempoEconomizadoMinutos());
        dto.setUltimaExecucao(Optional.ofNullable(automation.getUltimaExecucao()));
        dto.setTotalDeExecucoes(automation.getTotalDeExecucoes());
        return dto;
    }
}