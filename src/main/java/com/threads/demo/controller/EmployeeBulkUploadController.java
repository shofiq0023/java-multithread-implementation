package com.threads.demo.controller;

import com.threads.demo.service.EmployeeBulkUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employees/bulk-upload")
public class EmployeeBulkUploadController {

    private final EmployeeBulkUploadService service;

    // Normal thread (OS Thread)
    @PostMapping("/normal-threads")
    public ResponseEntity<String> processEmployeeWithNormalThreads(@RequestParam("file") MultipartFile file) throws IOException {
        return service.processEmployeeWithNormalThreads(file);
    }

    // Task-pool executor
    @PostMapping("/task-exec")
    public ResponseEntity<String> processEmployeeWithTaskPoolExecutor(@RequestParam("file") MultipartFile file) throws IOException {
        return service.processEmployeeWithTaskPoolExecutor(file);
    }

    // Async
    @PostMapping("/async")
    public ResponseEntity<String> processEmployeeWithAsyncMethodCall(@RequestParam("file") MultipartFile file) {
        return service.processEmployeeWithAsyncMethodCall(file);
    }

    // Virtual Thread
    @PostMapping("/virtual-threads")
    public ResponseEntity<String> processEmployeeWithVirtualThreads(@RequestParam("file") MultipartFile file) {
        return service.processEmployeeWithVirtualThreads(file);
    }

}
