package aptech_t2311e.example.examCSW.service;

import aptech_t2311e.example.examCSW.entiy.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    List<Employee> getAll();
    Employee create(Employee employee);
    Optional<Employee> update(Long id, Employee updated);
    Optional<Employee> getById(Long id);
}
