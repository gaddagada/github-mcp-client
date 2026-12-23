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
    
    public GitHubMCPService(SyncMcpToolCallbackProvider mcpToolProvider, ChatClient chatClient) {
        this.mcpToolProvider = mcpToolProvider;
        this.chatClient = chatClient;
    }

    // Retrieve all tools exposed by GitHub MCP Server 
    public List<GitHubToolResponse> getAvaliableTools(){
        ToolCallback[] toolCallbacks = 
            mcpToolProvider.getToolCallbacks(); 

        return Arrays.stream(toolCallbacks)
            .map(callback -> {
                var definition = 
                    callback.getToolDefinition();

                return new com.example.githubmcp.dto.GitHubToolResponse(
                    definition.name(), 
                    definition.description(), 
                    definition.inputSchema()
                );
            })
            .toList();
    } 

    // Communicate with GitHub through OpenAI and MCP
    public String chatWithGitHub(String question){
        return chatClient.prompt()
            .user(question)
            .call()
            .content();
    }
}
