package com.training.approval_workflow.exception;

public class InvalidApprovalTransitionException extends RuntimeException {
    public InvalidApprovalTransitionException(String message) {
        super(message);
    }
}
