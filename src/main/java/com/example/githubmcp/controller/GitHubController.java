package com.example.githubmcp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.githubmcp.dto.GitHubChatRequest;
import com.example.githubmcp.dto.GitHubRepositoryRequest;
import com.example.githubmcp.dto.GitHubToolResponse;
import com.example.githubmcp.service.GitHubMCPService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/github")
public class GitHubController {

    private final GitHubMCPService githubMCPService;

    public GitHubController(GitHubMCPService githubMCPService) {
        this.githubMCPService = githubMCPService;
    }

    // Retrieve available GitHub MCP tools
    @GetMapping("/tools")
    public ResponseEntity<List<GitHubToolResponse>> getAvailableTools() {

        return ResponseEntity.ok(
                githubMCPService.getAvailableTools()
        );
    }

    // Search GitHub repositories using MCP
    @PostMapping("/repos")
    public ResponseEntity<String> searchRepositories(
            @Valid @RequestBody GitHubRepositoryRequest request) {

        int perPage = request.perPage() != null
                ? request.perPage()
                : 10;

        return ResponseEntity.ok(
                githubMCPService.searchRepositories(
                        request.query(),
                        perPage
                )
        );
    }

    // Ask questions using OpenAI + GitHub MCP
    @PostMapping("/chat")
    public ResponseEntity<String> chatWithGitHub(
            @Valid @RequestBody GitHubChatRequest request) {

        return ResponseEntity.ok(
                githubMCPService.chatWithGitHub(
                        request.question()
                )
        );
    }
}