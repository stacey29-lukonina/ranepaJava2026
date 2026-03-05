package ru.ranepa.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Класс-модель сотрудника компании.
 * Содержит все данные о сотруднике и правила их валидации.
 */
public final class Employee {
    private final Long id;           // ID генерируется автоматически, не меняется
    private String name;              // Имя может меняться (если сотрудник взял псевдоним)
    private String position;          // Должность может меняться
    private double salary;            // Зарплата может меняться
    private final LocalDate hireDate; // Дата найма не меняется никогда

    /**
     * Конструктор с валидацией всех полей.
     *
     * @param id       уникальный идентификатор (не null)
     * @param name     имя сотрудника (не null, не пустое)
     * @param position должность (не null, не пустая)
     * @param salary   зарплата (не может быть отрицательной)
     * @param hireDate дата найма (не null, не в будущем)
     */
    public Employee(Long id, String name, String position, double salary, LocalDate hireDate) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be null or empty");
        }
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        if (hireDate == null) {
            throw new IllegalArgumentException("Hire date cannot be null");
        }
        if (hireDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Hire date cannot be in the future");
        }

        this.id = id;  // теперь разрешаем null
        this.name = name.trim();
        this.position = position.trim();
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Геттеры - для доступа к данным
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    // Сеттеры - для изменения данных (с валидацией)
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name.trim();
    }

    public void setPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be null or empty");
        }
        this.position = position.trim();
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        this.salary = salary;
    }

    /**
     * Переопределяем toString для красивого вывода.
     * Используем String.format для читаемости.
     */
    @Override
    public String toString() {
        return String.format(" ID: %d | %s | %s | %.2f | Дата найма: %s",
                id, name, position, salary, hireDate);
    }

    /**
     * Переопределяем equals и hashCode для корректной работы в коллекциях.
     * Следуем правилу: если объекты равны по id, то это один сотрудник.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(id, employee.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}