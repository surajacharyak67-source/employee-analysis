package org.example.service;


import org.example.model.Employee;

import java.util.*;

public class EmployeeService {

    public void buildHierarchy(Map<Integer, Employee> employees) {
        for (Employee emp : employees.values()) {
            if (emp.getManagerId() != null) {
                Employee manager = employees.get(emp.getManagerId());
                emp.setManager(manager);
                manager.addSubordinate(emp);
            }
        }
    }

    public void analyzeSalaries(Map<Integer, Employee> employees) {
        System.out.println("\n--- Salary Analysis ---");

        for (Employee manager : employees.values()) {
            if (manager.getSubordinates().isEmpty()) continue;

            double avg = manager.getSubordinates()
                    .stream()
                    .mapToDouble(Employee::getSalary)
                    .average()
                    .orElse(0);

            double min = avg * 1.2;
            double max = avg * 1.5;

            if (manager.getSalary() < min) {
                System.out.println(manager.getFullName() +
                        " is underpaid by " + (min - manager.getSalary()));
            } else if (manager.getSalary() > max) {
                System.out.println(manager.getFullName() +
                        " is overpaid by " + (manager.getSalary() - max));
            }
        }
    }

    public void analyzeReportingLines(Map<Integer, Employee> employees) {
        System.out.println("\n--- Reporting Line Analysis ---");

        for (Employee emp : employees.values()) {
            int depth = getDepth(emp);

            if (depth > 4) {
                System.out.println(emp.getFullName() +
                        " has " + (depth - 4) + " extra levels");
            }
        }
    }

    private int getDepth(Employee emp) {
        int depth = 0;
        while (emp.getManager() != null) {
            depth++;
            emp = emp.getManager();
        }
        return depth;
    }
}