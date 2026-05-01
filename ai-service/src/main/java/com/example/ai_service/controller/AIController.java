package com.example.ai_service.controller;


import com.example.ai_service.dto.PromptRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AIController
{

    private final ChatClient chatClient;

    public AIController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }


    @PostMapping("/generate")
    public String generate(@RequestBody PromptRequest request) {
        return chatClient.prompt()
                .user("You are a support assistant. Give a short helpful reply.\n" + request.getPrompt())
                .call()
                .content();
    }

}