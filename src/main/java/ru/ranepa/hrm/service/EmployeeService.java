package ru.ranepa.hrm.service;

import ru.ranepa.hrm.dto.EmployeeRequestDto;
import ru.ranepa.hrm.dto.EmployeeResponseDto;
import ru.ranepa.hrm.dto.EmployeeStatsDto;
import ru.ranepa.hrm.model.Employee;
import ru.ranepa.hrm.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    private EmployeeResponseDto toResponseDto(Employee employee) {
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getName(),
                employee.getPosition(),
                employee.getSalary(),
                employee.getHireDate()
        );
    }

    private Employee toEntity(EmployeeRequestDto dto) {
        return new Employee(
                dto.getName(),
                dto.getPosition(),
                dto.getSalary(),
                dto.getHireDate()
        );
    }

    public List<EmployeeResponseDto> getAllEmployees() {
        return repository.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public Optional<EmployeeResponseDto> getEmployeeById(Long id) {
        return repository.findById(id)
                .map(this::toResponseDto);
    }

    public EmployeeResponseDto createEmployee(EmployeeRequestDto requestDto) {
        Employee employee = toEntity(requestDto);
        Employee saved = repository.save(employee);
        return toResponseDto(saved);
    }

    public boolean deleteEmployee(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<EmployeeResponseDto> getEmployeesByPosition(String position) {
        return repository.findByPosition(position).stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<EmployeeResponseDto> getEmployeesBySalaryAbove(BigDecimal salary) {
        return repository.findBySalaryGreaterThanEqual(salary).stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public EmployeeStatsDto getStats() {
        List<Employee> employees = repository.findAll();

        if (employees.isEmpty()) {
            return new EmployeeStatsDto(0.0, null);
        }

        double avgSalary = employees.stream()
                .mapToDouble(e -> e.getSalary().doubleValue())
                .average()
                .orElse(0.0);

        Employee topEarner = employees.stream()
                .max((e1, e2) -> e1.getSalary().compareTo(e2.getSalary()))
                .orElse(null);

        return new EmployeeStatsDto(avgSalary, topEarner != null ? toResponseDto(topEarner) : null);
    }
}