package service;

import entities.Employee;

import java.util.List;

public interface EmployeeService {
    Boolean addEmployee(Employee employee);
    Boolean addEmployee(List<Employee> employees);
    List<Employee> getEmployees();
}
