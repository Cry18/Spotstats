package com.pcto.spotstats.controller;

import com.pcto.spotstats.service.CsvExportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * GET /api/export/classifica   → salva classifica_brani.csv
 */
@RestController
@RequestMapping("/api/export")
public class ExportController {

    @Autowired
    private CsvExportService csvExportService;

    @Value("${spotstats.export.path}")
    private String exportPath;

    @GetMapping("/classifica")
    public ResponseEntity<String> esportaClassifica() throws IOException {

        byte[] csvBytes = csvExportService.generaClassificaBrani();

        Path dir = Paths.get(exportPath);
        Files.createDirectories(dir);

        Path file = dir.resolve("classifica_brani.csv");
        Files.write(file, csvBytes);

        return ResponseEntity.ok("File salvato in: " + file.toAbsolutePath());
    }
}
