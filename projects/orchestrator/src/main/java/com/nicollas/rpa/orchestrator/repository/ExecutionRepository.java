package com.nicollas.rpa.orchestrator.repository;

import com.nicollas.rpa.orchestrator.model.Execution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ExecutionRepository extends JpaRepository<Execution, Long> {

    List<Execution> findByAutomationIdOrderByDataHoraInicioDesc(Long automationId);

    List<Execution> findByStatusOrderByDataHoraInicioDesc(String status);

    List<Execution> findByDataHoraInicioBetweenOrderByDataHoraInicioDesc(
            LocalDateTime start, LocalDateTime end);

    @Query("SELECT e FROM Execution e WHERE e.automation.id = :automationId AND e.status = :status")
    List<Execution> findByAutomationAndStatus(
            @Param("automationId") Long automationId, @Param("status") String status);

    @Query("SELECT e FROM Execution e WHERE e.dataHoraInicio >= :startDate")
    List<Execution> findAfterDate(@Param("startDate") LocalDateTime startDate);
}