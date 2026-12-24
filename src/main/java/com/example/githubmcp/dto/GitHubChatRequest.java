package com.example.githubmcp.dto;

import jakarta.validation.constraints.NotBlank;

public record GitHubChatRequest(
        @NotBlank(message = "Question cannot be empty")
        String question) {
}
