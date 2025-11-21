package com.example.agent_chatbot.web;


import com.example.agent_chatbot.agents.OllamaAgent;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatController {
    private OllamaAgent aiAgent;


    public ChatController(OllamaAgent aiAgent) {
        this.aiAgent = aiAgent;
    }

    @GetMapping(value = "/chat")
    public String chat(String query){
        return aiAgent.askAgent(query);
    }
}
