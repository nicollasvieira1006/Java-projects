package com.nicollas.rpa.orchestrator.controller;

import com.nicollas.rpa.orchestrator.exception.*;
import com.nicollas.rpa.orchestrator.model.*;
import com.nicollas.rpa.orchestrator.service.OrchestratorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/automations")
@Tag(description = "API para gerenciamento de automações RPA", tags = {"Orchestrator"})
public class OrchestratorController {

    @Autowired
    private OrchestratorService orchestratorService;

    // === CRUD AUTOMATIONS ===

    @Operation(
            summary = "Registrar nova automação",
            description = "Cadastra uma nova automação no sistema"
    )
    @ApiResponse(responseCode = "201", description = "Automação criada com sucesso",
            content = @Content(schema = @Schema(implementation = AutomationDTO.class)))
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @PostMapping
    public ResponseEntity<AutomationDTO> createAutomation(@RequestBody Automation automation) {
        Automation saved = orchestratorService.createAutomation(automation);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(AutomationDTO.fromEntity(saved));
    }

    @Operation(
            summary = "Listar todas as automações",
            description = "Retorna o lista de todas as automações cadastradas"
    )
    @ApiResponse(responseCode = "200", description = "Lista de automações",
            content = @Content(schema = @Schema(implementation = AutomationDTO.class)))
    @GetMapping
    public ResponseEntity<List<AutomationDTO>> getAllAutomations() {
        List<Automation> automations = orchestratorService.getAllAutomations();
        List<AutomationDTO> dtos = automations.stream()
                .map(AutomationDTO::fromEntity)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    @Operation(
            summary = "Buscar automação por ID",
            description = "Retorna os detalhes de uma automação específica"
    )
    @ApiResponse(responseCode = "200", description = "Automação encontrada",
            content = @Content(schema = @Schema(implementation = AutomationDTO.class)))
    @ApiResponse(responseCode = "404", description = "Automação não encontrada")
    @GetMapping("/{id}")
    public ResponseEntity<AutomationDTO> getAutomationById(@PathVariable Long id) {
        return orchestratorService.getAutomationById(id)
                .map(automation -> ResponseEntity.ok(AutomationDTO.fromEntity(automation)))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Atualizar automação",
            description = "Atualiza os dados de uma automação existente"
    )
    @ApiResponse(responseCode = "200", description = "Automação atualizada",
            content = @Content(schema = @Schema(implementation = AutomationDTO.class)))
    @ApiResponse(responseCode = "404", description = "Automação não encontrada")
    @PutMapping("/{id}")
    public ResponseEntity<AutomationDTO> updateAutomation(@PathVariable Long id, @RequestBody Automation automationDetails) {
        return ResponseEntity.ok(AutomationDTO.fromEntity(
                orchestratorService.updateAutomation(id, automationDetails)
        ));
    }

    @Operation(
            summary = "Remover automação",
            description = "Remove uma automação do sistema"
    )
    @ApiResponse(responseCode = "204", description = "Automação removida")
    @ApiResponse(responseCode = "404", description = "Automação não encontrada")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAutomation(@PathVariable Long id) {
        orchestratorService.deleteAutomation(id);
        return ResponseEntity.noContent().build();
    }

    // === EXECUTIONS ===

    @Operation(
            summary = "Executar automação",
            description = "Executa uma automação específica e registra o resultado"
    )
    @ApiResponse(responseCode = "200", description = "Execução iniciada",
            content = @Content(schema = @Schema(implementation = Execution.class)))
    @ApiResponse(responseCode = "400", description = "Automação inativa")
    @ApiResponse(responseCode = "404", description = "Automação não encontrada")
    @PostMapping("/{id}/execute")
    public ResponseEntity<Execution> executeAutomation(@PathVariable Long id) {
        Execution execution = orchestratorService.executeAutomation(id);
        return ResponseEntity.ok(execution);
    }

    @Operation(
            summary = "Histórico de execuções",
            description = "Retorna o histórico de execuções de uma automação"
    )
    @ApiResponse(responseCode = "200", description = "Histórico de execuções",
            content = @Content(schema = @Schema(implementation = Execution.class)))
    @GetMapping("/{id}/executions")
    public ResponseEntity<List<Execution>> getExecutionHistory(@PathVariable Long id) {
        List<Execution> history = orchestratorService.getExecutionHistory(id);
        return ResponseEntity.ok(history);
    }

    @Operation(
            summary = "Últimas execuções",
            description = "Retorna as últimas execuções de todas as automações"
    )
    @ApiResponse(responseCode = "200", description = "Últimas execuções",
            content = @Content(schema = @Schema(implementation = Execution.class)))
    @GetMapping("/recent")
    public ResponseEntity<List<Execution>> getRecentExecutions(@RequestParam(defaultValue = "10") int limit) {
        List<Execution> recent = orchestratorService.getRecentExecutions(limit);
        return ResponseEntity.ok(recent);
    }

    // === ESTATÍSTICAS ===

    @Operation(
            summary = "Contar automações ativas",
            description = "Retorna a quantidade de automações com status ATIVO"
    )
    @ApiResponse(responseCode = "200", description = "Contagem",
            content = @Content(schema = @Schema(type = "integer")))
    @GetMapping("/stats/ativas")
    public ResponseEntity<Long> countAtivas() {
        return ResponseEntity.ok(orchestratorService.countAtivas());
    }

    @Operation(
            summary = "Contar automações inativas",
            description = "Retorna a quantidade de automações com status INATIVO"
    )
    @ApiResponse(responseCode = "200", description = "Contagem",
            content = @Content(schema = @Schema(type = "integer")))
    @GetMapping("/stats/inativas")
    public ResponseEntity<Long> countInativas() {
        return ResponseEntity.ok(orchestratorService.countInativas());
    }

    @Operation(
            summary = "Total de automações",
            description = "Retorna o total de automações cadastradas"
    )
    @ApiResponse(responseCode = "200", description = "Total",
            content = @Content(schema = @Schema(type = "integer")))
    @GetMapping("/stats/total")
    public ResponseEntity<Long> countTotal() {
        return ResponseEntity.ok(orchestratorService.countTotal());
    }

    @Operation(
            summary = "Tempo total economizado",
            description = "Retorna o total de minutos economizados pelas execuções"
    )
    @ApiResponse(responseCode = "200", description = "Tempo em minutos",
            content = @Content(schema = @Schema(type = "number", format = "double")))
    @GetMapping("/stats/tempo-economizado")
    public ResponseEntity<Double> getTempoTotalEconomizado() {
        return ResponseEntity.ok(orchestratorService.getTempoTotalEconomizado());
    }
}