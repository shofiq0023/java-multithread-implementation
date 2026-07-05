package com.threads.demo.service;

import com.threads.demo.entity.Employee;
import com.threads.demo.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskPoolService {
    private final ExcelReaderService excelReaderService;
    private final EmployeeRepository employeeRepository;
    private final ExecutorService taskExecutor;

    public void processWithTaskPoolExecutor(MultipartFile file) throws IOException {
        try (InputStream inputStream = file.getInputStream(); Workbook workbook = WorkbookFactory.create(inputStream)) {

            Sheet sheet = workbook.getSheetAt(0);

            List<Employee> employeesToBeSaved = new ArrayList<>();
            for (Row row : sheet) {
                if (row.getRowNum() == 0) {
                    continue;
                }

                employeesToBeSaved.add(excelReaderService.extractEmployeeFromRow(row));

                if (employeesToBeSaved.size() == 1000) {
                    log.info("Trying to save 1k row to Database!");
                    List<Employee> batch = new ArrayList<>(employeesToBeSaved);
                    taskExecutor.execute(() -> employeeRepository.saveAll(batch));
                    employeesToBeSaved.clear();
                }
            }

            if (!employeesToBeSaved.isEmpty()) {
                employeeRepository.saveAll(employeesToBeSaved);
            }
        }
    }
}
