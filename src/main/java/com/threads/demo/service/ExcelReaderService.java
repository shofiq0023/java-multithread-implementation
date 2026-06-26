package com.threads.demo.service;

import com.threads.demo.entity.Employee;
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

@Service
public class ExcelReaderService {

    public List<Employee> readAndPrintExcel(MultipartFile file) throws IOException {
        List<Employee> employeeList = new ArrayList<>();

        try (InputStream inputStream = file.getInputStream();
             Workbook workbook = WorkbookFactory.create(inputStream)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {

                // Skip header row
                if (row.getRowNum() == 0) {
                    continue;
                }

                employeeList.add(extractEmployeeFromRow(row));
            }
        }

        return employeeList;
    }

    public Employee extractEmployeeFromRow(Row row) {
        long id = (long) row.getCell(0).getNumericCellValue();
        String name = row.getCell(1).getStringCellValue();
        String email = row.getCell(2).getStringCellValue();
        String department = row.getCell(3).getStringCellValue();
        double salary = row.getCell(4).getNumericCellValue();

        return Employee.builder()
                .name(name)
                .email(email)
                .department(department)
                .salary(salary)
                .build();
    }
}