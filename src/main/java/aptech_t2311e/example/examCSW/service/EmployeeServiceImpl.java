package aptech_t2311e.example.examCSW.service;

import aptech_t2311e.example.examCSW.entiy.Employee;
import aptech_t2311e.example.examCSW.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeServiceImpl(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Employee> getAll() {
        return repo.findAll();
    }

    @Override
    public Employee create(Employee employee) {
        return repo.save(employee);
    }

    @Override
    public Optional<Employee> update(Long id, Employee updated) {
        return repo.findById(id).map(found -> {
            if (updated.getName() != null) found.setName(updated.getName());
            if (updated.getSalary() != null) found.setSalary(updated.getSalary());
            return repo.save(found);
        });
    }

    @Override
    public Optional<Employee> getById(Long id) {
        return repo.findById(id);
    }
}
