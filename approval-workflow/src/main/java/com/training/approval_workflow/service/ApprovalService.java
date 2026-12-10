package com.training.approval_workflow.service;

import java.time.Instant;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

import com.training.approval_workflow.dto.ApprovalCreateRequest;
import com.training.approval_workflow.dto.ApprovalResponse;
import com.training.approval_workflow.dto.DecisionRequest;
import com.training.approval_workflow.exception.InvalidApprovalTransitionException;
import com.training.approval_workflow.exception.ResourceNotFoundException;
import com.training.approval_workflow.model.ApprovalRequest;
import com.training.approval_workflow.model.ApprovalStatus;
import com.training.approval_workflow.repository.ApprovalRequestRepository;

@Service
public class ApprovalService {

    private final ApprovalRequestRepository approvalRepository;

    public ApprovalService(ApprovalRequestRepository approvalRepository) {
        this.approvalRepository = approvalRepository;
    }

    public ApprovalResponse create(ApprovalCreateRequest request) {
        Instant now = Instant.now();
        ApprovalRequest approval = new ApprovalRequest();
        approval.setRequestType(request.getRequestType().trim().toUpperCase(Locale.ROOT));
        approval.setTitle(request.getTitle().trim());
        approval.setDescription(request.getDescription().trim());
        approval.setRequestedBy(request.getRequestedBy().trim());
        approval.setStatus(ApprovalStatus.PENDING);
        approval.setCreatedAt(now);
        approval.setUpdatedAt(now);
        return toResponse(approvalRepository.save(approval));
    }

    public List<ApprovalResponse> findAll(ApprovalStatus status) {
        List<ApprovalRequest> approvals = status == null
                ? approvalRepository.findAllByOrderByCreatedAtDesc()
                : approvalRepository.findByStatusOrderByCreatedAtDesc(status);
        return approvals.stream().map(this::toResponse).toList();
    }

    public ApprovalResponse findById(String id) {
        return toResponse(findApproval(id));
    }

    public ApprovalResponse approve(String id, DecisionRequest decision) {
        return decide(id, decision, ApprovalStatus.APPROVED);
    }

    public ApprovalResponse reject(String id, DecisionRequest decision) {
        if (decision.getComments() == null || decision.getComments().isBlank()) {
            throw new IllegalArgumentException("A reason is required when rejecting a request");
        }
        return decide(id, decision, ApprovalStatus.REJECTED);
    }

    private ApprovalResponse decide(String id, DecisionRequest decision, ApprovalStatus targetStatus) {
        ApprovalRequest approval = findApproval(id);
        if (approval.getStatus() != ApprovalStatus.PENDING) {
            throw new InvalidApprovalTransitionException(
                    "Only PENDING requests can be reviewed; this request is " + approval.getStatus());
        }

        approval.setStatus(targetStatus);
        approval.setReviewer(decision.getReviewer().trim());
        approval.setDecisionComments(decision.getComments() == null ? "" : decision.getComments().trim());
        approval.setUpdatedAt(Instant.now());
        return toResponse(approvalRepository.save(approval));
    }

    private ApprovalRequest findApproval(String id) {
        return approvalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Approval request not found with ID: " + id));
    }

    private ApprovalResponse toResponse(ApprovalRequest approval) {
        return new ApprovalResponse(approval.getId(), approval.getRequestType(), approval.getTitle(),
                approval.getDescription(), approval.getRequestedBy(), approval.getStatus(),
                approval.getCreatedAt(), approval.getUpdatedAt(), approval.getReviewer(),
                approval.getDecisionComments());
    }
}
