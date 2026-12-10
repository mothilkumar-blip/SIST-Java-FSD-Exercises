package com.training.approval_workflow.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Approval Workflow API", version = "1.0",
        description = "Submit, review, approve, and reject workflow requests"))
public class OpenApiConfig {
}
