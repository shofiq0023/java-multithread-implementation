package com.threads.demo.controller;

import com.threads.demo.service.ExcelGeneratorService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.io.OutputStream;

@RestController
@RequiredArgsConstructor
public class ExcelExportController {

    private final ExcelGeneratorService excelGeneratorService;

    @GetMapping("/api/employees/export")
    public void exportEmployees(
            @RequestParam(defaultValue = "100000") int count,
            HttpServletResponse response) throws IOException {

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=employees_" + count + ".xlsx");

        OutputStream out = response.getOutputStream();
        excelGeneratorService.generateEmployeeExcel(out, count);
        out.flush();
    }
}