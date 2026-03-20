package ru.ranepa.hrm.repository;

import ru.ranepa.hrm.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Найти по должности
    List<Employee> findByPosition(String position);

    // Найти с зарплатой больше или равной
    List<Employee> findBySalaryGreaterThanEqual(BigDecimal salary);
}
