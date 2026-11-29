package com.nicollas.rpa.document.repository;

import com.nicollas.rpa.document.model.ExtractedData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ExtractedDataRepository extends JpaRepository<ExtractedData, Long> {

    Optional<ExtractedData> findByFileName(String fileName);

    List<ExtractedData> findByStatus(String status);

    @Query("SELECT e FROM ExtractedData e WHERE e.extractedTotal.compareTo(e.expectedTotal) = 0")
    List<ExtractedData> findByTotalMatch();

    @Query("SELECT e FROM ExtractedData e WHERE e.extractedTotal.compareTo(e.expectedTotal) != 0")
    List<ExtractedData> findByTotalDivergence();

    @Query("SELECT e FROM ExtractedData e WHERE e.lineDigitavel LIKE :pattern")
    List<ExtractedData> findByLineDigitavelPattern(@Param("pattern") String pattern);
}