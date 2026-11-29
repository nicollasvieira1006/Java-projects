package com.nicollas.rpa.document.service;

import com.nicollas.rpa.document.model.ExtractedData;
import com.nicollas.rpa.document.repository.ExtractedDataRepository;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextExtractor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class DocumentExtractorService {

    @Autowired
    private ExtractedDataRepository extractedDataRepository;

    // Extrair dados de um arquivo PDF enviado via multipart
    public ExtractedData extractFromMultipart(MultipartFile file) throws IOException {
        ExtractedData data = new ExtractedData();
        data.setFileName(file.getOriginalFilename());

        try (PDDocument document = PDDocument.load(file.getInputStream())) {
            String text = PDFTextExtractor.getTextDocument(document).getText();

            data.setRawText(text);

            // Extrair total (procurar por pattern de valor monetário)
            BigDecimal extractedTotal = extractTotal(text);
            data.setExtractedTotal(extractedTotal);

            // Extrair linha digitável (pattern brasileiro: BBBB-BBBBB-BC)
            String lineDigitavel = extractLineDigitavel(text);
            data.setLineDigitavel(lineDigitavel);

            // Extrair data de emissão (pattern dd/MM/yyyy)
            LocalDate issueDate = extractDate(text, "issue");
            data.setIssueDate(issueDate);

            // Extrair data de vencimento (pattern dd/MM/yyyy)
            LocalDate dueDate = extractDate(text, "due");
            data.setDueDate(dueDate);

            // Extrair nome do fornecedor
            String vendorName = extractVendorName(text);
            data.setVendorName(vendorName);

            // Definir status baseado na extração
            data.setStatus("SUCESSO");

        } catch (Exception e) {
            data.setStatus("ERRO");
            data.setRawText("Erro na extração: " + e.getMessage());
        }

        return extractedDataRepository.save(data);
    }

    // Extrair total monetário do texto
    private BigDecimal extractTotal(String text) {
        // Pattern para valores em formato brasileiro: R$ 1.234,56 ou 1234.56
        String regex = "R?\\$?\\s?([0-9]{1,3}(\\.[0-9]{3})*([,][0-9]{2})?)";
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            String value = matcher.group(1);
            // Remover pontos de milhar e substituir vírgula por ponto
            value = value.replace(".", "").replace(",", ".");
            try {
                return new BigDecimal(value);
            } catch (Exception e) {
                return BigDecimal.ZERO;
            }
        }
        return BigDecimal.ZERO;
    }

    // Extrair linha digitável (formato: BBBB-BBBBB-BC)
    private String extractLineDigitavel(String text) {
        // Pattern brasileiro de linha digitável: 4 grupos de números
        Pattern pattern = Pattern.compile("(\\d{4})-(\\d{5})-(\\d{1})(\\d{1})");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(0);
        }
        // Tentar pattern alternativo
        pattern = Pattern.compile("(\\d{4})\\s(\\d{5})\\s(\\d{1})(\\d{1})");
        matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(0).replace(" ", "-");
        }
        return "";
    }

    // Extrair data do texto
    private LocalDate extractDate(String text, String type) {
        // Pattern dd/MM/yyyy
        java.util.regex.Pattern datePattern = java.util.regex.Pattern.compile("(\\d{2})/(\\d{2})/(\\d{4})");
        Matcher matcher = datePattern.matcher(text);
        if (matcher.find()) {
            try {
                int day = Integer.parseInt(matcher.group(1));
                int month = Integer.parseInt(matcher.group(2));
                int year = Integer.parseInt(matcher.group(3));
                return LocalDate.of(year, month, day);
            } catch (Exception e) {
                return null;
            }
        }
        return null;
    }

    // Extrair nome do fornecedor
    private String extractVendorName(String text) {
        // Procurar por linhas que pareçam nomes de empresas (sem números no início)
        String[] lines = text.split("\\r?\\n");
        for (String line : lines) {
            if (line.matches("^[A-Za-záéíóúÀ-ÿ .]{3,50}$")) {
                return line.trim();
            }
        }
        return "Não identificado";
    }
}