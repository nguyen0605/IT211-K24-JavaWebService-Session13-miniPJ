package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.request.EmployeeRequestDto;
import com.example.employeemanagement.dto.response.EmployeeResponseDto;
import com.example.employeemanagement.exception.EmployeeNotFoundException;
import com.example.employeemanagement.service.EmployeeService;
import jakarta.validation.Valid;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployees() {
        logger.info("Đã nhận yêu cầu lấy danh sách nhân viên");
        try {
            return ResponseEntity.ok(employeeService.getAllEmployees());
        } catch (Exception ex) {
            logger.error("Có lỗi khi lấy danh sách nhân viên", ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeById(@PathVariable Long id) {
        logger.info("Đã nhận yêu cầu lấy thông tin nhân viên có id: {}", id);
        try {
            return ResponseEntity.ok(employeeService.getEmployeeById(id));
        } catch (EmployeeNotFoundException ex) {
            logger.warn("Không tìm thấy nhân viên với id: {}", id);
            return ResponseEntity.notFound().build();
        } catch (Exception ex) {
            logger.error("Có lỗi khi lấy nhân viên với id: {}", id, ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<EmployeeResponseDto> addEmployee(@Valid @RequestBody EmployeeRequestDto requestDto) {
        logger.info("Đã nhận yêu cầu thêm mới nhân viên");
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.addEmployee(requestDto));
        } catch (Exception ex) {
            logger.error("Có lỗi khi thêm mới nhân viên", ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDto requestDto
    ) {
        logger.info("Đã nhận yêu cầu cập nhật nhân viên có id: {}", id);
        try {
            return ResponseEntity.ok(employeeService.updateEmployee(id, requestDto));
        } catch (EmployeeNotFoundException ex) {
            logger.warn("Không tìm thấy nhân viên với id: {}", id);
            return ResponseEntity.notFound().build();
        } catch (Exception ex) {
            logger.error("Có lỗi khi cập nhật nhân viên với id: {}", id, ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        logger.info("Đã nhận yêu cầu xóa nhân viên có id: {}", id);
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.noContent().build();
        } catch (EmployeeNotFoundException ex) {
            logger.warn("Không tìm thấy nhân viên với id: {}", id);
            return ResponseEntity.notFound().build();
        } catch (Exception ex) {
            logger.error("Có lỗi khi xóa nhân viên với id: {}", id, ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
