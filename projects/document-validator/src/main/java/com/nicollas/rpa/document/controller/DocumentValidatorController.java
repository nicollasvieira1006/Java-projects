package com.nicollas.rpa.document.controller;

import com.nicollas.rpa.document.exception.*;
import com.nicollas.rpa.document.model.ExtractedData;
import com.nicollas.rpa.document.model.ExtractedDataDTO;
import com.nicollas.rpa.document.service.DocumentExtractorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/documents")
@Tag(description = "API para validação e extrator de documentos", tags = {"DocumentValidator"})
public class DocumentValidatorController {

    @Autowired
    private DocumentExtractorService documentExtractorService;

    @Operation(
            summary = "Extrair dados de um documento PDF",
            description = "Extrai totais, linhas digitáveis e metadados de um arquivo PDF enviado"
    )
    @ApiResponse(responseCode = "200", description = "Dados extraídos com sucesso",
            content = @Content(schema = @Schema(implementation = ExtractedDataDTO.class)))
    @ApiResponse(responseCode = "400", description = "Arquivo inválido ou erro na extração")
    @PostMapping("/extract")
    public ResponseEntity<ExtractedDataDTO> extractDocument(@RequestParam("file") MultipartFile file) {
        try {
            ExtractedData data = documentExtractorService.extractFromMultipart(file);
            ExtractedDataDTO dto = new ExtractedDataDTO();
            dto.setId(data.getId());
            dto.setFileName(data.getFileName());
            dto.setExtractedTotal(data.getExtractedTotal());
            dto.setExpectedTotal(data.getExpectedTotal());
            dto.setLineDigitavel(data.getLineDigitavel());
            dto.setIssueDate(data.getIssueDate());
            dto.setDueDate(data.getDueDate());
            dto.setVendorName(data.getVendorName());
            dto.setStatus(data.getStatus());
            dto.setRawText(data.getRawText());
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            ExtractedDataDTO dto = new ExtractedDataDTO();
            dto.setStatus("ERRO");
            dto.setMessage("Erro ao processar arquivo: " + e.getMessage());
            return ResponseEntity.badRequest().body(dto);
        }
    }

    @Operation(
            summary = "Validar total de documento",
            description = "Valida se o total extraído bate com o total esperado"
    )
    @ApiResponse(responseCode = "200", description = "Resultado da validação",
            content = @Content(schema = @Schema(implementation = Boolean.class)))
    @GetMapping("/validate-total")
    public ResponseEntity<Boolean> validateTotal(
            @RequestParam("extracted") BigDecimal extracted,
            @RequestParam("expected") BigDecimal expected) {
        boolean matches = extracted.compareTo(expected) == 0;
        return ResponseEntity.ok(matches);
    }
}