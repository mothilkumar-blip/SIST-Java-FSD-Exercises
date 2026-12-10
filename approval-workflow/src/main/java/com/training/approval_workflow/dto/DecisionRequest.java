package com.training.approval_workflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DecisionRequest {

    @NotBlank(message = "Reviewer name is required")
    @Size(max = 100, message = "Reviewer name cannot exceed 100 characters")
    private String reviewer;

    @Size(max = 500, message = "Comments cannot exceed 500 characters")
    private String comments;

    public String getReviewer() { return reviewer; }
    public void setReviewer(String reviewer) { this.reviewer = reviewer; }
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
}
