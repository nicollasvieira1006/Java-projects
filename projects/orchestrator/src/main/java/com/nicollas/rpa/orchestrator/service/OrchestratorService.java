package com.nicollas.rpa.orchestrator.service;

import com.nicollas.rpa.orchestrator.model.Automation;
import com.nicollas.rpa.orchestrator.model.Execution;
import com.nicollas.rpa.orchestrator.repository.AutomationRepository;
import com.nicollas.rpa.orchestrator.repository.ExecutionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrchestratorService {

    @Autowired
    private AutomationRepository automationRepository;

    @Autowired
    private ExecutionRepository executionRepository;

    // CRUD de Automações

    public Automation createAutomation(Automation automation) {
        automation.setStatus("INATIVO");
        automation.setTotalDeExecucoes(0);
        automation.setTempoEconomizadoMinutos(0.0);
        return automationRepository.save(automation);
    }

    public List<Automation> getAllAutomations() {
        return automationRepository.findAll();
    }

    public Optional<Automation> getAutomationById(Long id) {
        return automationRepository.findById(id);
    }

    public Automation updateAutomation(Long id, Automation automationDetails) {
        Automation automation = automationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Automação não encontrada com ID: " + id));
        automation.setNome(automationDetails.getNome());
        automation.setDescricao(automationDetails.getDescricao());
        automation.setTipo(automationDetails.getTipo());
        automation.setScriptPath(automationDetails.getScriptPath());
        return automationRepository.save(automation);
    }

    public void deleteAutomation(Long id) {
        automationRepository.deleteById(id);
    }

    // Execução de Automação

    @Transactional
    public Execution executeAutomation(Long automationId) {
        Automation automation = automationRepository.findById(automationId)
                .orElseThrow(() -> new ResourceNotFoundException("Automação não encontrada com ID: " + automationId));

        if (!"ATIVO".equals(automation.getStatus())) {
            throw new ValidationException("A automação está inativa. Ative-a antes de executar.");
        }

        // Marcar como executando
        automation.marcarComoExecutando();
        automationRepository.save(automation);

        // Criar registro de execução
        Execution execution = new Execution();
        execution.setAutomation(automation);
        execution.setDataHoraInicio(LocalDateTime.now());
        execution.setStatus("EXECUTANDO");

        // Executar o script (simulação)
        try {
            // Simular execução de script - em produção chamaria o script real
            Thread.sleep(500); // Simular tempo de execução

            // Simular resultado bem-sucedido
            long tempoSimuladoSegundos = 5;
            execution.setDataHoraFim(LocalDateTime.now());
            execution.setTempoExecucaoSegundos((double) tempoSimuladoSegundos);
            execution.setStatus("SUCESSO");

            // Atualizar automação com sucesso
            automation.marcarComoSucesso(tempoSimuladoSegundos);
            automationRepository.save(automation);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            execution.setStatus("FALHA");
            execution.setErro("Execução interrompida: " + e.getMessage());
            automation.marcarComoFalha("Execução interrompida");
            automationRepository.save(automation);
        } catch (Exception e) {
            execution.setStatus("FALHA");
            execution.setErro("Erro durante execução: " + e.getMessage());
            automation.marcarComoFalha(e.getMessage());
            automationRepository.save(automation);
        }

        return executionRepository.save(execution);
    }

    // Busca de histórico

    public List<Execution> getExecutionHistory(Long automationId) {
        return executionRepository.findByAutomationIdOrderByDataHoraInicioDesc(automationId);
    }

    public List<Execution> getRecentExecutions(int limit) {
        return executionRepository.findTopByOrderByDataHoraInicioDesc(limit);
    }

    // Estatísticas

    public Long countAtivas() {
        return automationRepository.countByStatus("ATIVO");
    }

    public Long countInativas() {
        return automationRepository.countByStatus("INATIVO");
    }

    public Long countTotal() {
        return automationRepository.count();
    }

    public Double getTempoTotalEconomizado() {
        return automationRepository.somaTempoEconomizado();
    }
}