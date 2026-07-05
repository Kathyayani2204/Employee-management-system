package com.example.ems.service;

import com.example.ems.entity.Employee;
import com.example.ems.entity.LeaveRequest;
import com.example.ems.exception.EmployeeNotFoundException;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LeaveService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveService(LeaveRequestRepository leaveRequestRepository, EmployeeRepository employeeRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.employeeRepository = employeeRepository;
    }

    public LeaveRequest applyLeave(Integer employeeId, LeaveRequest request) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }

        List<LeaveRequest> existing = leaveRequestRepository.findByEmployeeId(employeeId);
        boolean overlaps = existing.stream().anyMatch(lr ->
                !request.getStartDate().isAfter(lr.getEndDate()) &&
                !request.getEndDate().isBefore(lr.getStartDate()));
        if (overlaps) {
            throw new IllegalArgumentException("Leave dates overlap with an existing request");
        }

        request.setEmployee(employee);
        request.setStatus("PENDING");
        return leaveRequestRepository.save(request);
    }

    public LeaveRequest approveLeave(Integer leaveId) {
        LeaveRequest lr = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new EmployeeNotFoundException("Leave request not found"));
        lr.setStatus("APPROVED");
        return leaveRequestRepository.save(lr);
    }
}