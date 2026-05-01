package com.example.ticket_service;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient("AI-SERVICE")
public interface AIClient {
    @PostMapping("/ai/generate")
    String generate(@RequestBody PromptRequest request);
}
