package com.example.employeemanagement.mapper;

import com.example.employeemanagement.dto.request.EmployeeRequestDto;
import com.example.employeemanagement.dto.response.EmployeeResponseDto;
import com.example.employeemanagement.model.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequestDto requestDto) {
        return new Employee(
                null,
                requestDto.getFullName(),
                requestDto.getDepartment(),
                requestDto.getSalary()
        );
    }

    public void updateEntity(Employee employee, EmployeeRequestDto requestDto) {
        employee.setFullName(requestDto.getFullName());
        employee.setDepartment(requestDto.getDepartment());
        employee.setSalary(requestDto.getSalary());
    }

    public EmployeeResponseDto toResponseDto(Employee employee) {
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getFullName(),
                employee.getDepartment(),
                employee.getSalary()
        );
    }
}
