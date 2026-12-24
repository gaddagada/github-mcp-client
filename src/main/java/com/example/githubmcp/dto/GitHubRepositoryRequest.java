package com.example.githubmcp.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record GitHubRepositoryRequest(

        @NotBlank(message = "Search query cannot be empty")
        String query,

        @Min(value = 1, message = "Minimum perPage is 1")
        @Max(value = 100, message = "Maximum perPage is 100")
        Integer perPage

) {
}