package com.example.ems.service;

import com.example.ems.dto.EmployeeDTO;
import com.example.ems.entity.Employee;
import com.example.ems.exception.EmployeeNotFoundException;
import com.example.ems.repository.DepartmentRepository;
import com.example.ems.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void getEmployeeById_whenExists_returnsDTO() {
        Employee emp = new Employee();
        emp.setId(1);
        emp.setName("Alice");
        emp.setEmail("alice@x.com");
        emp.setSalary(60000.0);

        when(employeeRepository.findById(1)).thenReturn(Optional.of(emp));

        EmployeeDTO result = employeeService.getEmployeeById(1);

        assertEquals("Alice", result.getName());
        assertEquals("alice@x.com", result.getEmail());
        verify(employeeRepository, times(1)).findById(1);
    }

    @Test
    void getEmployeeById_whenNotFound_throwsException() {
        when(employeeRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class,
                () -> employeeService.getEmployeeById(99));
    }

    @Test
    void createEmployee_savesAndReturnsDTO() {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setName("Bob");
        dto.setEmail("bob@x.com");
        dto.setSalary(55000.0);

        when(passwordEncoder.encode("plainPassword")).thenReturn("hashedPassword");
        when(employeeRepository.save(any(Employee.class))).thenAnswer(invocation -> {
            Employee saved = invocation.getArgument(0);
            saved.setId(10);
            return saved;
        });

        EmployeeDTO result = employeeService.createEmployee(dto, "plainPassword");

        assertEquals("Bob", result.getName());
        assertEquals("bob@x.com", result.getEmail());
        verify(employeeRepository, times(1)).save(any(Employee.class));
    }

    @Test
    void updateEmployee_whenExists_updatesAndReturnsDTO() {
        Employee existing = new Employee();
        existing.setId(1);
        existing.setName("Old Name");
        existing.setEmail("old@x.com");
        existing.setSalary(50000.0);

        EmployeeDTO updateDto = new EmployeeDTO();
        updateDto.setName("New Name");
        updateDto.setEmail("new@x.com");
        updateDto.setSalary(70000.0);

        when(employeeRepository.findById(1)).thenReturn(Optional.of(existing));
        when(employeeRepository.save(any(Employee.class))).thenAnswer(invocation -> invocation.getArgument(0));

        EmployeeDTO result = employeeService.updateEmployee(1, updateDto);

        assertEquals("New Name", result.getName());
        assertEquals("new@x.com", result.getEmail());
        assertEquals(70000.0, result.getSalary());
    }

    @Test
    void updateEmployee_whenNotFound_throwsException() {
        when(employeeRepository.findById(99)).thenReturn(Optional.empty());

        EmployeeDTO dto = new EmployeeDTO();
        dto.setName("Anyone");

        assertThrows(EmployeeNotFoundException.class,
                () -> employeeService.updateEmployee(99, dto));
    }

    @Test
    void deleteEmployee_whenExists_deletesSuccessfully() {
        when(employeeRepository.existsById(1)).thenReturn(true);

        employeeService.deleteEmployee(1);

        verify(employeeRepository, times(1)).deleteById(1);
    }

    @Test
    void deleteEmployee_whenNotExists_throwsException() {
        when(employeeRepository.existsById(5)).thenReturn(false);

        assertThrows(EmployeeNotFoundException.class,
                () -> employeeService.deleteEmployee(5));

        verify(employeeRepository, never()).deleteById(5);
    }
}