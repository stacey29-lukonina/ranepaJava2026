package ru.ranepa.hrm;

import com.fasterxml.jackson.databind.ObjectMapper;
import ru.ranepa.hrm.dto.EmployeeRequestDto;
import ru.ranepa.hrm.model.Employee;
import ru.ranepa.hrm.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class HrmSpringApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EmployeeRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void shouldCreateEmployee() throws Exception {
        EmployeeRequestDto request = new EmployeeRequestDto(
                "Тестовый", "Tester", new BigDecimal("50000"), LocalDate.now()
        );

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Тестовый"))
                .andExpect(jsonPath("$.position").value("Tester"));
    }

    @Test
    void shouldGetAllEmployees() throws Exception {
        repository.save(new Employee("Иван", "Dev", new BigDecimal("100000"), LocalDate.now()));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Иван"));
    }

    @Test
    void shouldReturnNotFoundForMissingEmployee() throws Exception {
        mockMvc.perform(get("/api/employees/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldGetStats() throws Exception {
        repository.save(new Employee("Иван", "Dev", new BigDecimal("100000"), LocalDate.now()));
        repository.save(new Employee("Анна", "Manager", new BigDecimal("150000"), LocalDate.now()));

        mockMvc.perform(get("/api/employees/stats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.averageSalary").value(125000.0))
                .andExpect(jsonPath("$.topEarner.name").value("Анна"));
    }
}