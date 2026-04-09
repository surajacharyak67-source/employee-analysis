package org.example.util;

import org.example.model.Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class CsvReader {

    public static Map<Integer, Employee> readEmployees(String filePath) throws Exception {
        Map<Integer, Employee> map = new HashMap<>();

        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line = br.readLine(); // skip header

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");

            int id = Integer.parseInt(parts[0]);
            String firstName = parts[1];
            String lastName = parts[2];
            double salary = Double.parseDouble(parts[3]);
            Integer managerId = parts.length > 4 ? Integer.parseInt(parts[4]) : null;

            Employee emp = new Employee(id, firstName, lastName, salary, managerId);
            map.put(id, emp);
        }

        br.close();
        return map;
    }
}

// sample csv for refernce
//Id,firstName,lastName,salary,managerId
//123,Joe,Doe,60000,
//124,Martin,Chekov,45000,123
//125,Bob,Ronstad,47000,123
//300,Alice,Hasacat,50000,124
//305,Brett,Hardleaf,34000,300