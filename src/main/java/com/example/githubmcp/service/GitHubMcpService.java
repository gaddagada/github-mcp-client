package com.example.githubmcp.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.stereotype.Service;

import com.example.githubmcp.dto.GitHubToolResponse;

@Service
public class GitHubMCPService {

    private final SyncMcpToolCallbackProvider mcpToolProvider;

    private final ChatClient chatClient;

    public GitHubMCPService(
            SyncMcpToolCallbackProvider mcpToolProvider,
            ChatClient chatClient) {

        this.mcpToolProvider = mcpToolProvider;
        this.chatClient = chatClient;
    }

    // 1. Retrieve available GitHub MCP tools
    public List<GitHubToolResponse> getAvailableTools() {

        ToolCallback[] toolCallbacks =
                mcpToolProvider.getToolCallbacks();

        return Arrays.stream(toolCallbacks)
                .map(callback -> {

                    var definition = callback.getToolDefinition();

                    return new GitHubToolResponse(
                            definition.name(),
                            definition.description(),
                            definition.inputSchema()
                    );
                })
                .toList();
    }

    // 2. Search GitHub repositories directly through MCP
    public String searchRepositories(String query, int perPage) {

        ToolCallback searchTool = Arrays.stream(
                mcpToolProvider.getToolCallbacks()
        )
        .filter(callback ->
                callback.getToolDefinition()
                        .name()
                        .equals("search_repositories")
        )
        .findFirst()
        .orElseThrow(() ->
                new IllegalStateException(
                        "search_repositories tool not found"
                )
        );

        String arguments = """
                {
                    "query": "%s",
                    "perPage": %d,
                    "minimal_output": true
                }
                """.formatted(
                        escapeJson(query),
                        perPage
                );

        return searchTool.call(arguments);
    }

    // 3. Communicate with GitHub through OpenAI + MCP
    public String chatWithGitHub(String question) {

        return chatClient.prompt()
                .user(question)
                .call()
                .content();
    }

    // Escape JSON string values
    private String escapeJson(String value) {

        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");
    }
}