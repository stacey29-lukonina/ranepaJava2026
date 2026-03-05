package ru.ranepa.repository;

import ru.ranepa.model.Employee;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Репозиторий для хранения сотрудников в памяти.
 * Имитирует работу с базой данных.
 */
public class EmployeeRepository {
    // Используем ConcurrentHashMap для потокобезопасности
    private final Map<Long, Employee> storage = new ConcurrentHashMap<>();
    private Long currentId = 1L;

    /**
     * Сохраняет сотрудника в хранилище.
     * Если у сотрудника нет ID, генерирует новый.
     *
     * @param employee сотрудник для сохранения
     * @return сохраненный сотрудник с присвоенным ID
     */
    public Employee save(Employee employee) {
        Objects.requireNonNull(employee, "Employee cannot be null");

        // Создаем нового сотрудника, чтобы не менять переданный объект
        Employee employeeToSave;
        if (employee.getId() == null) {
            // DRY - не дублируем логику создания
            employeeToSave = new Employee(
                    currentId++,
                    employee.getName(),
                    employee.getPosition(),
                    employee.getSalary(),
                    employee.getHireDate()
            );
        } else {
            employeeToSave = employee;
        }

        storage.put(employeeToSave.getId(), employeeToSave);
        return employeeToSave;
    }

    /**
     * Возвращает всех сотрудников.
     * Создаем копию списка, чтобы внешний код не мог изменить хранилище.
     *
     * @return неизменяемый список сотрудников
     */
    public List<Employee> findAll() {
        return List.copyOf(storage.values());
    }

    /**
     * Ищет сотрудника по ID.
     * Возвращает Optional - никогда null!
     *
     * @param id идентификатор сотрудника
     * @return Optional с сотрудником или пустой Optional
     */
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    /**
     * Удаляет сотрудника по ID.
     *
     * @param id идентификатор сотрудника
     * @return true если сотрудник был удален, false если не найден
     */
    public boolean delete(Long id) {
        return storage.remove(id) != null;
    }

    /**
     * Проверяет существование сотрудника по ID.
     *
     * @param id идентификатор сотрудника
     * @return true если сотрудник существует
     */
    public boolean exists(Long id) {
        return storage.containsKey(id);
    }

    /**
     * Возвращает количество сотрудников.
     *
     * @return количество сотрудников
     */
    public int count() {
        return storage.size();
    }
}