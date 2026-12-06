package com.flowforge.pipeline.config;

import jakarta.validation.constraints.*;

public record JobConfigRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank String pipelineId,
        @NotBlank @Size(max = 2000) String command,
        @Min(1) @Max(86400) int timeoutSeconds,
        @Min(0) @Max(10) int maxRetries
) {}
