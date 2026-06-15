package com.example.employeemanagement.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.employeemanagement.dto.request.EmployeeRequestDto;
import com.example.employeemanagement.dto.response.EmployeeResponseDto;
import com.example.employeemanagement.exception.EmployeeNotFoundException;
import com.example.employeemanagement.mapper.EmployeeMapper;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void getAllEmployees_ReturnList() {
        List<Employee> employees = List.of(
                new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0),
                new Employee(2L, "Tran Thi B", "HR", 12000000.0)
        );

        when(employeeRepository.findAll()).thenReturn(employees);

        when(employeeMapper.toResponseDto(employees.get(0)))
                .thenReturn(new EmployeeResponseDto(1L, "Nguyen Van A", "Engineering", 15000000.0));
        when(employeeMapper.toResponseDto(employees.get(1)))
                .thenReturn(new EmployeeResponseDto(2L, "Tran Thi B", "HR", 12000000.0));

        List<EmployeeResponseDto> result = employeeService.getAllEmployees();

        assertEquals(2, result.size());
        assertEquals("Nguyen Van A", result.get(0).getFullName());
    }

    @Test
    void getById_Found() {
        Employee employee = new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        EmployeeResponseDto responseDto = new EmployeeResponseDto(1L, "Nguyen Van A", "Engineering", 15000000.0);
        when(employeeMapper.toResponseDto(employee)).thenReturn(responseDto);

        EmployeeResponseDto result = employeeService.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void getById_NotFound_ThrowException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> employeeService.getEmployeeById(99L));
    }

    @Test
    void addEmployee_Success() {
        EmployeeRequestDto input = new EmployeeRequestDto("Nguyen Van A", "Engineering", 15000000.0);
        Employee mapped = new Employee(null, "Nguyen Van A", "Engineering", 15000000.0);
        Employee saved = new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0);
        EmployeeResponseDto responseDto = new EmployeeResponseDto(1L, "Nguyen Van A", "Engineering", 15000000.0);

        when(employeeMapper.toEntity(input)).thenReturn(mapped);
        when(employeeRepository.save(mapped)).thenReturn(saved);
        when(employeeMapper.toResponseDto(saved)).thenReturn(responseDto);

        EmployeeResponseDto result = employeeService.addEmployee(input);

        assertEquals(1L, result.getId());
        assertEquals("Engineering", result.getDepartment());
    }

    @Test
    void deleteEmployee_RemovesCorrectElement() {
        Employee employee = new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository, times(1)).delete(employee);
    }
}
