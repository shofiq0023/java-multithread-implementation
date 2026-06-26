package com.threads.demo.service;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Random;

@Service
public class ExcelGeneratorService {

    private static final String[] DEPARTMENTS = {
            "Engineering", "HR", "Finance", "Marketing", "Sales", "Operations", "IT Support"
    };

    private static final String[] FIRST_NAMES = {
            "John", "Jane", "Alex", "Emily", "Michael", "Sarah", "David", "Laura",
            "Robert", "Anna", "Daniel", "Sophia", "James", "Olivia", "William"
    };

    private static final String[] LAST_NAMES = {
            "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller",
            "Davis", "Rodriguez", "Martinez", "Hernandez", "Lopez", "Gonzalez", "Wilson"
    };

    public void generateEmployeeExcel(OutputStream outputStream, int recordCount) throws IOException {

        // SXSSFWorkbook keeps only a window of rows in memory at a time (default 100)
        SXSSFWorkbook workbook = new SXSSFWorkbook(100);
        workbook.setCompressTempFiles(true); // compress temp files to save disk space

        try {
            SXSSFSheet sheet = workbook.createSheet("Employees");

            // Header row
            Row header = sheet.createRow(0);
            String[] columns = {"ID", "Name", "Email", "Department", "Salary"};
            for (int i = 0; i < columns.length; i++) {
                Cell cell = header.createCell(i);
                cell.setCellValue(columns[i]);
            }

            Random random = new Random();

            for (int i = 1; i <= recordCount; i++) {
                Row row = sheet.createRow(i);

                String firstName = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
                String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
                String fullName = firstName + " " + lastName;
                String email = (firstName + "." + lastName + i + "@example.com").toLowerCase();
                String department = DEPARTMENTS[random.nextInt(DEPARTMENTS.length)];
                double salary = 30000 + (random.nextDouble() * 70000); // 30k - 100k

                row.createCell(0).setCellValue(i);
                row.createCell(1).setCellValue(fullName);
                row.createCell(2).setCellValue(email);
                row.createCell(3).setCellValue(department);
                row.createCell(4).setCellValue(Math.round(salary * 100.0) / 100.0);

                // Flush rows to disk periodically (every 1000 rows) to free memory
                if (i % 1000 == 0) {
                    sheet.flushRows(100);
                }
            }

            workbook.write(outputStream);

        } finally {
            workbook.dispose(); // cleans up temporary files created on disk
            workbook.close();
        }
    }
}