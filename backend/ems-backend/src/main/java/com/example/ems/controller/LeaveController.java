package com.example.ems.controller;

import com.example.ems.entity.LeaveRequest;
import com.example.ems.service.LeaveService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leave-requests")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @PostMapping("/{employeeId}")
    public ResponseEntity<LeaveRequest> apply(@PathVariable Integer employeeId, @RequestBody LeaveRequest request) {
        return ResponseEntity.ok(leaveService.applyLeave(employeeId, request));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<LeaveRequest> approve(@PathVariable Integer id) {
        return ResponseEntity.ok(leaveService.approveLeave(id));
    }
}