package org.example;


import org.example.model.Employee;
import org.example.service.EmployeeService;
import org.example.util.CsvReader;

import java.util.Map;

public class Main {

    public static void main(String[] args) {
        try {
            String filePath = "employees.csv";

            Map<Integer, Employee> employees = CsvReader.readEmployees(filePath);

            EmployeeService service = new EmployeeService();
            service.buildHierarchy(employees);

            service.analyzeSalaries(employees);
            service.analyzeReportingLines(employees);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}