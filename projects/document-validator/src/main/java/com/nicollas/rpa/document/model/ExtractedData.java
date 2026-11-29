package com.nicollas.rpa.document.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "extracted_data")
public class ExtractedData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String fileName;

    @Column(name = "extracted_total", precision = 19, 2)
    private BigDecimal extractedTotal;

    @Column(name = "expected_total", precision = 19, 2)
    private BigDecimal expectedTotal;

    @Column(columnDefinition = "TEXT")
    private String lineDigitavel;

    @Column(name = "issue_date")
    private LocalDate issueDate;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(length = 200)
    private String vendorName;

    @Column(length = 50)
    private String status; // SUCESSO, DIVERGENCIA, ERRO

    @Column(columnDefinition = "TEXT")
    private String rawText;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public BigDecimal getExtractedTotal() { return extractedTotal; }
    public void setExtractedTotal(BigDecimal extractedTotal) { this.extractedTotal = extractedTotal; }
    public BigDecimal getExpectedTotal() { return expectedTotal; }
    public void setExpectedTotal(BigDecimal expectedTotal) { this.expectedTotal = expectedTotal; }
    public String getLineDigitavel() { return lineDigitavel; }
    public void setLineDigitavel(String lineDigitavel) { this.lineDigitavel = lineDigitavel; }
    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getRawText() { return rawText; }
    public void setRawText(String rawText) { this.rawText = rawText; }
}