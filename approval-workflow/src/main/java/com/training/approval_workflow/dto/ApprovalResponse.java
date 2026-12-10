package com.training.approval_workflow.dto;

import java.time.Instant;

import com.training.approval_workflow.model.ApprovalStatus;

public record ApprovalResponse(
        String id,
        String requestType,
        String title,
        String description,
        String requestedBy,
        ApprovalStatus status,
        Instant createdAt,
        Instant updatedAt,
        String reviewer,
        String decisionComments) {
}
