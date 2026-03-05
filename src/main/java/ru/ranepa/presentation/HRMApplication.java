package ru.ranepa.presentation;

import ru.ranepa.model.Employee;
import ru.ranepa.repository.EmployeeRepository;
import ru.ranepa.service.HRMService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Консольное приложение для управления сотрудниками.
 */
public class HRMApplication {
    private static final String EXIT_COMMAND = "6";
    private static final Scanner scanner = new Scanner(System.in);
    private static HRMService service;

    public static void main(String[] args) {
        // Инициализация
        EmployeeRepository repository = new EmployeeRepository();
        service = new HRMService(repository);

        System.out.println("=== Система управления персоналом HRM Lite ===");
        System.out.println("Добро пожаловать!");

        // Бесконечный цикл с меню
        while (true) {
            printMenu();
            String choice = scanner.nextLine();

            if (EXIT_COMMAND.equals(choice)) {
                System.out.println("До свидания!");
                break;
            }

            processChoice(choice);
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("МЕНЮ:");
        System.out.println("1. Показать всех сотрудников");
        System.out.println("2. Добавить сотрудника");
        System.out.println("3. Удалить сотрудника");
        System.out.println("4. Найти сотрудника по ID");
        System.out.println("5. Статистика");
        System.out.println("6. Выход");
        System.out.print("Выберите опцию: ");
    }

    private static void processChoice(String choice) {
        switch (choice) {
            case "1":
                showAllEmployees();
                break;
            case "2":
                addEmployee();
                break;
            case "3":
                deleteEmployee();
                break;
            case "4":
                findEmployeeById();
                break;
            case "5":
                showStatistics();
                break;
            default:
                System.out.println("Неверный выбор. Попробуйте снова.");
        }
    }

    private static void showAllEmployees() {
        List<Employee> employees = service.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("Список сотрудников пуст");
            return;
        }

        System.out.println("\n СПИСОК СОТРУДНИКОВ:");
        employees.forEach(System.out::println);
    }

    private static void addEmployee() {
        System.out.println("\n ДОБАВЛЕНИЕ СОТРУДНИКА:");

        try {
            System.out.print("Имя: ");
            String name = scanner.nextLine();

            System.out.print("Должность: ");
            String position = scanner.nextLine();

            System.out.print("Зарплата: ");
            double salary = Double.parseDouble(scanner.nextLine());

            Employee added = service.addEmployee(name, position, salary);
            System.out.println("Сотрудник добавлен с ID: " + added.getId());

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: зарплата должна быть числом");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void deleteEmployee() {
        System.out.println("\n УДАЛЕНИЕ СОТРУДНИКА:");

        try {
            System.out.print("ID сотрудника: ");
            Long id = Long.parseLong(scanner.nextLine());

            boolean deleted = service.deleteEmployee(id);
            if (deleted) {
                System.out.println("Сотрудник удален");
            } else {
                System.out.println("Сотрудник с ID " + id + " не найден");
            }

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом");
        }
    }

    private static void findEmployeeById() {
        System.out.println("\n ПОИСК СОТРУДНИКА:");

        try {
            System.out.print("ID сотрудника: ");
            Long id = Long.parseLong(scanner.nextLine());

            Optional<Employee> employee = service.getEmployeeById(id);

            if (employee.isPresent()) {
                System.out.println("Найден:");
                System.out.println(employee.get());
            } else {
                System.out.println("Сотрудник с ID " + id + " не найден");
            }

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом");
        }
    }

    private static void showStatistics() {
        System.out.println("\n СТАТИСТИКА:");

        double avgSalary = service.calculateAverageSalary();
        Optional<Employee> topEarner = service.findTopEarner();

        System.out.printf("Средняя зарплата: %.2f\n", avgSalary);

        if (topEarner.isPresent()) {
            Employee top = topEarner.get();
            System.out.printf("Самый высокооплачиваемый: %s (%.2f)\n",
                    top.getName(), top.getSalary());
        } else {
            System.out.println("Нет данных для расчета");
        }
    }
}