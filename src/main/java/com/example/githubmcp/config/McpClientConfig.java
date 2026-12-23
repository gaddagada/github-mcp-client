package com.example.githubmcp.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpClientConfig {
    @Bean 
    public ChatClient chatClient(
        ChatClient.Builder chatClientBuilder, 
            SyncMcpToolCallbackProvider mcpTools){

            return chatClientBuilder 
                .defaultTools(mcpTools)
                .build();
    }
}
