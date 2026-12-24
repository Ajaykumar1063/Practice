package com.example.restapiweek1.controller;

import com.example.restapiweek1.dto.EmployeeDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v2")
@RestControllerAdvice
public class EmployeeController2 {
    List<EmployeeDto> employees = new ArrayList<>();

    @GetMapping("/employees")
    @Operation(summary = "Get employee details", description = "Returns details of an employee")
    @ApiResponse(responseCode = "200",
            description = "Successful retrieval of employee details",
            content = @Content(mediaType = "application/json"))
    public List<EmployeeDto> getEmployees() {
        return employees;
    }

    @GetMapping("/employee/{name}")
    public EmployeeDto getEmployeeByName(@PathVariable String name) {
        for(EmployeeDto emp : employees) {
            if(emp.getName().equals(name)) {
                return emp;
            }
        }
        return null;
    }

    @PostMapping("/employee")
    public String addEmployee(@Valid @RequestBody EmployeeDto employee) {
        employees.add(employee);
        return "Employee added successfully";
    }

    @DeleteMapping("/employee")
    public String deleteEmployee(@RequestParam String name) {
        employees.removeIf(emp -> emp.getName().equals(name));
        return "Employee deleted successfully";
    }

    @PutMapping("/employee/{name}")
    public String updateEmployee(@PathVariable String name, @Valid @RequestBody EmployeeDto updatedEmployee) {
        for(EmployeeDto emp : employees) {
            if(emp.getName().equals(name)) {
                emp.setDepartment(updatedEmployee.getDepartment());
                emp.setSalary(updatedEmployee.getSalary());
                emp.setEmail(updatedEmployee.getEmail());
                return "Employee updated successfully";
            }
        }
        return "Employee not found";
    }

    @PatchMapping("/employee/{name}")
    public String patchEmployee(@PathVariable String name, @RequestBody EmployeeDto updatedEmployee) {
        for(EmployeeDto emp : employees) {
            if(emp.getName().equals(name)) {
                if(updatedEmployee.getDepartment() != null) {
                    emp.setDepartment(updatedEmployee.getDepartment());
                }
                if(updatedEmployee.getSalary() != 0) {
                    emp.setSalary(updatedEmployee.getSalary());
                }
                if(updatedEmployee.getEmail() != null) {
                    emp.setEmail(updatedEmployee.getEmail());
                }
                return "Employee patched successfully";
            }
        }
        return "Employee not found";
    }

    @ExceptionHandler(Exception.class)
    public String handleException(Exception e){
        return "An error occurred "+e.getLocalizedMessage();
    }

}
