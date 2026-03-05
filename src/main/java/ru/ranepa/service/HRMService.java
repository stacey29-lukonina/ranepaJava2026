package ru.ranepa.service;

import ru.ranepa.model.Employee;
import ru.ranepa.repository.EmployeeRepository;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Сервис для работы с сотрудниками.
 * Содержит всю бизнес-логику приложения.
 */
public class HRMService {
    private static final double MIN_SALARY = 0.0;
    private static final double DEFAULT_SALARY = 30000.0;

    private final EmployeeRepository repository;

    public HRMService(EmployeeRepository repository) {
        this.repository = Objects.requireNonNull(repository, "Repository cannot be null");
    }

    /**
     * Добавляет нового сотрудника.
     *
     * @param name     имя сотрудника
     * @param position должность
     * @param salary   зарплата
     * @return созданный сотрудник
     */
    public Employee addEmployee(String name, String position, double salary) {
        // Валидация на уровне сервиса (дополнительная защита)
        validateEmployeeData(name, position, salary);

        Employee employee = new Employee(
                null,
                name,
                position,
                salary,
                LocalDate.now()
        );

        return repository.save(employee);
    }

    /**
     * Валидация данных сотрудника.
     * Вынесена в отдельный метод (DRY).
     */
    private void validateEmployeeData(String name, String position, double salary) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be empty");
        }
        if (salary < MIN_SALARY) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
    }

    /**
     * Возвращает всех сотрудников.
     */
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    /**
     * Ищет сотрудника по ID.
     */
    public Optional<Employee> getEmployeeById(Long id) {
        if (id == null || id <= 0) {
            return Optional.empty();
        }
        return repository.findById(id);
    }

    /**
     * Удаляет сотрудника по ID.
     */
    public boolean deleteEmployee(Long id) {
        if (id == null || id <= 0) {
            return false;
        }
        return repository.delete(id);
    }

    /**
     * Рассчитывает среднюю зарплату по компании.
     * Используем Stream API вместо цикла.
     *
     * @return средняя зарплата или 0.0 если сотрудников нет
     */
    public double calculateAverageSalary() {
        List<Employee> employees = repository.findAll();

        // Guard clause - если список пуст, сразу возвращаем 0
        if (employees.isEmpty()) {
            return 0.0;
        }

        return employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
    }

    /**
     * Находит самого высокооплачиваемого сотрудника.
     *
     * @return Optional с сотрудником или пустой Optional
     */
    public Optional<Employee> findTopEarner() {
        return repository.findAll().stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
    }

    /**
     * Фильтрует сотрудников по должности.
     *
     * @param position должность для фильтрации
     * @return список сотрудников на указанной должности
     */
    public List<Employee> getEmployeesByPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            return List.of(); // пустой список, но не null
        }

        return repository.findAll().stream()
                .filter(e -> e.getPosition().equalsIgnoreCase(position.trim()))
                .collect(Collectors.toList());
    }

    /**
     * Находит сотрудников с зарплатой выше указанной.
     *
     * @param threshold пороговое значение
     * @return список сотрудников
     */
    public List<Employee> findEmployeesWithSalaryAbove(double threshold) {
        return repository.findAll().stream()
                .filter(e -> e.getSalary() > threshold)
                .collect(Collectors.toList());
    }
}