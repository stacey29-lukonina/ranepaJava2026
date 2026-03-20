package ru.ranepa.hrm.controller;

import ru.ranepa.hrm.dto.EmployeeRequestDto;
import ru.ranepa.hrm.dto.EmployeeResponseDto;
import ru.ranepa.hrm.dto.EmployeeStatsDto;
import ru.ranepa.hrm.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public List<EmployeeResponseDto> getAllEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeById(@PathVariable Long id) {
        return service.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponseDto createEmployee(@RequestBody EmployeeRequestDto requestDto) {
        return service.createEmployee(requestDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        boolean deleted = service.deleteEmployee(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/position/{position}")
    public List<EmployeeResponseDto> getEmployeesByPosition(@PathVariable String position) {
        return service.getEmployeesByPosition(position);
    }

    @GetMapping("/salary-above")
    public List<EmployeeResponseDto> getEmployeesBySalaryAbove(@RequestParam BigDecimal salary) {
        return service.getEmployeesBySalaryAbove(salary);
    }

    @GetMapping("/stats")
    public EmployeeStatsDto getStats() {
        return service.getStats();
    }
}
