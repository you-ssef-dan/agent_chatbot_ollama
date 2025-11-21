package com.example.agent_chatbot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class OllamaAgent {

    private final ChatClient chatClient;

    public OllamaAgent(ChatClient.Builder builder, ChatMemory memory, ToolCallbackProvider tools) {

        Arrays.stream(tools.getToolCallbacks()).forEach(toolCallback -> {
            System.out.println("=====================================");
            System.out.println(toolCallback.getToolDefinition());
            System.out.println("=====================================");
                }
        );
        this.chatClient = builder
                .defaultSystem("""
                        Vous e^tes un assistant qui se charge de répondre aux question de l'utilisateur
                        en fonction du contexte fourni.
                        Si aucun contexte n'est fourni, répond avec JE NE SAIS PAS!!
                        """)
                .defaultToolCallbacks(tools)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(memory).build())
                .build();
    }

    public String askAgent(String query){
        return chatClient.prompt()
                .user(query)
                .call()
                .content();
    }
}
