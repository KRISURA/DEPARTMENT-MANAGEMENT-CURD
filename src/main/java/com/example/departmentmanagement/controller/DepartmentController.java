package com.example.departmentmanagement.controller;

import com.example.departmentmanagement.model.Department;
import com.example.departmentmanagement.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping
    public Department add(@RequestBody Department d) {
        return service.addDepartment(d);
    }

    @GetMapping
    public List<Department> getAll() {
        return service.getAllDepartments();
    }

    @PutMapping("/{id}")
    public Department update(@PathVariable Long id,
                             @RequestBody Department d) {
        return service.updateDepartment(id, d);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteDepartment(id);
    }
}
