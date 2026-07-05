package com.example.ems.service;

import com.example.ems.entity.Employee;
import com.example.ems.entity.LeaveRequest;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.repository.LeaveRequestRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LeaveServiceTest {

    @Mock private LeaveRequestRepository leaveRequestRepository;
    @Mock private EmployeeRepository employeeRepository;
    @InjectMocks private LeaveService leaveService;

    @Test
    void applyLeave_whenOverlapping_throwsException() {
        Employee emp = new Employee();
        emp.setId(1);
        when(employeeRepository.findById(1)).thenReturn(Optional.of(emp));

        LeaveRequest existing = new LeaveRequest();
        existing.setStartDate(LocalDate.of(2026, 8, 1));
        existing.setEndDate(LocalDate.of(2026, 8, 5));
        when(leaveRequestRepository.findByEmployeeId(1)).thenReturn(List.of(existing));

        LeaveRequest newRequest = new LeaveRequest();
        newRequest.setStartDate(LocalDate.of(2026, 8, 3));
        newRequest.setEndDate(LocalDate.of(2026, 8, 7));

        assertThrows(IllegalArgumentException.class,
                () -> leaveService.applyLeave(1, newRequest));
    }

    @Test
    void applyLeave_whenValid_savesRequest() {
        Employee emp = new Employee();
        emp.setId(1);
        when(employeeRepository.findById(1)).thenReturn(Optional.of(emp));
        when(leaveRequestRepository.findByEmployeeId(1)).thenReturn(List.of());
        when(leaveRequestRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        LeaveRequest newRequest = new LeaveRequest();
        newRequest.setStartDate(LocalDate.of(2026, 9, 1));
        newRequest.setEndDate(LocalDate.of(2026, 9, 3));

        LeaveRequest result = leaveService.applyLeave(1, newRequest);

        assertEquals("PENDING", result.getStatus());
        verify(leaveRequestRepository).save(newRequest);
    }
}