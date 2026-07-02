package com.cabbooking.controller;

import com.cabbooking.entity.Employee;
import com.cabbooking.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public Employee addEmployee(
            @RequestBody Employee employee) {

        return service.save(employee);
    }

    @GetMapping
    public List<Employee> getEmployees() {

        return service.getAll();
    }

    @GetMapping("/{id}")
    public Employee getEmployee(
            @PathVariable Long id) {

        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(
            @PathVariable Long id) {

        service.delete(id);

        return "Employee deleted successfully";
    }

}
