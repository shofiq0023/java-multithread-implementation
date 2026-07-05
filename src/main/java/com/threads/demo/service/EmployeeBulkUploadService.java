package com.threads.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class EmployeeBulkUploadService {

    private final ExcelReaderService excelReaderService;
    private final RawThreadService rawThreadService;
    private final TaskPoolService taskPoolService;

    private boolean invalidFile(MultipartFile file) {
        if (file.isEmpty()) {
            return true;
        }

        String filename = file.getOriginalFilename();
        return filename == null || !(filename.endsWith(".xlsx") || filename.endsWith(".xls"));
    }

    public ResponseEntity<String> processEmployeeWithNormalThreads(MultipartFile file) throws IOException {
        if (invalidFile(file)) return ResponseEntity.badRequest().body("Invalid file");

        rawThreadService.processWithRawThread(file);

        return ResponseEntity.ok("The employees information are being processed!");
    }

    public ResponseEntity<String> processEmployeeWithTaskPoolExecutor(MultipartFile file) throws IOException {
        if (invalidFile(file)) return ResponseEntity.badRequest().body("Invalid file");

        taskPoolService.processWithTaskPoolExecutor(file);

        return ResponseEntity.ok("The employees information are being processed!");
    }


    public ResponseEntity<String> processEmployeeWithAsyncMethodCall(MultipartFile file) {
        if (invalidFile(file)) {
            return ResponseEntity.badRequest().body("Invalid file");
        }

        try {
            excelReaderService.readAndPrintExcel(file);
            return ResponseEntity.ok("The employees information are being processed!");
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Error processing file: " + e.getMessage());
        }
    }

    public ResponseEntity<String> processEmployeeWithVirtualThreads(MultipartFile file) {
        if (invalidFile(file)) {
            return ResponseEntity.badRequest().body("Invalid file");
        }

        try {
            excelReaderService.readAndPrintExcel(file);
            return ResponseEntity.ok("The employees information are being processed!");
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Error processing file: " + e.getMessage());
        }
    }
}
