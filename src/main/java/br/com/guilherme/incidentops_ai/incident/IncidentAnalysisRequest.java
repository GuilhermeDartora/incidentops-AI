package br.com.guilherme.incidentops_ai.incident;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record IncidentAnalysisRequest(
        @NotBlank(message = "Title is required")
        String title,

        @NotBlank(message = "Severity is required")
        String severity,

        @NotBlank(message = "Description is required")
        String description,

        @NotEmpty(message = "At least one affected service is required")
        List<String> affectedServices,

        @NotEmpty(message = "At least one log entry is required")
        List<String> logs
) {
}