package com.nicollas.rpa.document.model;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExtractedDataDTO {

    private Long id;
    private String fileName;
    private BigDecimal extractedTotal;
    private BigDecimal expectedTotal;
    private String lineDigitavel;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private String vendorName;
    private String status;
    private String rawText;
}