package io.github.anuvansh99.dockyard.dto;

import java.util.Map;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateProjectRequest(
        @NotBlank String repoUrl,
        String branch,
        String rootDirectory,
        @NotBlank String runtime,
        @NotBlank String buildCommand,
        @NotBlank String startCommand,
        @Min(1) @Max(65535) Integer port,
        Map<@NotBlank String, @NotNull String> environmentVariables
) {
    public CreateProjectRequest {
        rootDirectory = rootDirectory == null ? "." : rootDirectory;
        port = port == null ? 8080 : port;
        environmentVariables = environmentVariables == null ? Map.of() : environmentVariables;
    }

    // Commands, repository URLs, and environment values can contain credentials.
    @Override
    public String toString() {
        return "CreateProjectRequest[port=" + port + ", environmentVariableCount="
                + environmentVariables.size() + "]";
    }
}
