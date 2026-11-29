package com.practice.department;
import java.util.List;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final List<Department> departments = List.of(new Department(10L, "Engineering"), new Department(20L, "Human Resources"));
    @GetMapping public List<Department> all() { return departments; }
    @GetMapping("/{id}") public Department byId(@PathVariable Long id) {
        return departments.stream().filter(d -> d.id().equals(id)).findFirst().orElseThrow(() -> new DepartmentNotFoundException(id));
    }
}
