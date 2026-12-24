package com.example.restapiweek1.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EmployeeDto {

    @NotNull(message = "name cannot be null")
    private String name;
    @NotBlank
    private String department;
    @Min(value = 10000 ,message = "salary must be above 10000")
    private double salary;
    @Email
    private String email;
}
