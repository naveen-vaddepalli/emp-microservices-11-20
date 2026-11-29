package com.practice.employee;
import java.util.List;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final List<Employee> employees = List.of(new Employee(1L, "Asha", 10L), new Employee(2L, "Rahul", 20L));
    @GetMapping public List<Employee> all() { return employees; }
    @GetMapping("/{id}") public Employee byId(@PathVariable Long id) {
        return employees.stream().filter(e -> e.id().equals(id)).findFirst().orElseThrow(() -> new EmployeeNotFoundException(id));
    }
}
