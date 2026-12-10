package com.training.approval_workflow.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.training.approval_workflow.dto.ApprovalCreateRequest;
import com.training.approval_workflow.dto.ApprovalResponse;
import com.training.approval_workflow.dto.DecisionRequest;
import com.training.approval_workflow.model.ApprovalStatus;
import com.training.approval_workflow.service.ApprovalService;

@RestController
@RequestMapping("/api/approvals")
public class ApprovalController {

    private final ApprovalService approvalService;

    public ApprovalController(ApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    @PostMapping
    public ResponseEntity<ApprovalResponse> create(@Valid @RequestBody ApprovalCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(approvalService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<ApprovalResponse>> findAll(
            @RequestParam(required = false) ApprovalStatus status) {
        return ResponseEntity.ok(approvalService.findAll(status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApprovalResponse> findById(@PathVariable String id) {
        return ResponseEntity.ok(approvalService.findById(id));
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<ApprovalResponse> approve(@PathVariable String id,
            @Valid @RequestBody DecisionRequest decision) {
        return ResponseEntity.ok(approvalService.approve(id, decision));
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<ApprovalResponse> reject(@PathVariable String id,
            @Valid @RequestBody DecisionRequest decision) {
        return ResponseEntity.ok(approvalService.reject(id, decision));
    }
}
