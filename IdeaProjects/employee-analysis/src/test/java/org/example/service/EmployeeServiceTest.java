package org.example.service;


import org.example.model.Employee;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeServiceTest {

    @Test
    public void testHierarchyBuild() {
        Map<Integer, Employee> map = new HashMap<>();

        Employee ceo = new Employee(1, "CEO", "Test", 10000, null);
        Employee emp = new Employee(2, "Emp", "Test", 5000, 1);

        map.put(1, ceo);
        map.put(2, emp);

        EmployeeService service = new EmployeeService();
        service.buildHierarchy(map);

        assertEquals(1, ceo.getSubordinates().size());
        assertEquals(ceo, emp.getManager());
    }
}