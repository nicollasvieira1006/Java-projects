package com.nicollas.rpa.orchestrator.repository;

import com.nicollas.rpa.orchestrator.model.Automation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AutomationRepository extends JpaRepository<Automation, Long> {

    Optional<Automation> findByNome(String nome);

    Optional<Automation> findByTipo(String tipo);

    List<Automation> findByStatus(String status);

    @Query("SELECT a FROM Automation a WHERE a.status = :status ORDER BY a.ultimaExecucao DESC")
    List<Automation> findLatestByStatus(@Param("status") String status);

    @Query("SELECT a FROM Automation a ORDER BY a.totalDeExecucoes DESC")
    List<Automation> findTopByExecutionCount(int limit);
}