package com.training.approval_workflow.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.training.approval_workflow.model.ApprovalRequest;
import com.training.approval_workflow.model.ApprovalStatus;

public interface ApprovalRequestRepository extends MongoRepository<ApprovalRequest, String> {
    List<ApprovalRequest> findAllByOrderByCreatedAtDesc();
    List<ApprovalRequest> findByStatusOrderByCreatedAtDesc(ApprovalStatus status);
}
