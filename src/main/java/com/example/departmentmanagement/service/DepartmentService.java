package com.example.departmentmanagement.service;

import com.example.departmentmanagement.model.Department;
import com.example.departmentmanagement.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DepartmentService {

    private final DepartmentRepository repo;

    public DepartmentService(DepartmentRepository repo) {
        this.repo = repo;
    }

    public Department addDepartment(Department d) {
        return repo.save(d);
    }

    public List<Department> getAllDepartments() {
        return repo.findAll();
    }

    public Department updateDepartment(Long id, Department d) {
        Department existing = repo.findById(id).orElseThrow();
        existing.setName(d.getName());
        return repo.save(existing);
    }

    public void deleteDepartment(Long id) {
        repo.deleteById(id);
    }
}
