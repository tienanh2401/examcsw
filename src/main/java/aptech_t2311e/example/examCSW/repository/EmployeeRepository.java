package aptech_t2311e.example.examCSW.repository;

import aptech_t2311e.example.examCSW.entiy.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
