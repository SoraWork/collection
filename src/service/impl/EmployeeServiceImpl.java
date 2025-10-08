package service.impl;

import entities.Employee;
import service.EmployeeService;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {
    private final List<Employee> employeeList = new ArrayList<>();
    private final List<Employee> empList = new LinkedList<>();

    @Override
    public Boolean addEmployee(Employee employee) {
        if (employee == null) {
            return false;
        }
        return employeeList.add(employee);
    }

    @Override
    public Boolean addEmployee(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            return false;
        }
        return employeeList.addAll(employees);
    }

    @Override
    public List<Employee> getEmployees() {
        return new ArrayList<>(employeeList);
    }
}
