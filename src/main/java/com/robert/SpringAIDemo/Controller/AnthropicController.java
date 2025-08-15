package com.robert.SpringAIDemo.Controller;

import ch.qos.logback.core.net.server.Client;
import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/anthropic")
@CrossOrigin("*")
@RestController
public class AnthropicController {

    private ChatClient chatClient;

    public AnthropicController(AnthropicChatModel anthropicChatModel) {
        this.chatClient = ChatClient.create(anthropicChatModel);
    }

    public ResponseEntity<String> getAnswerFromAI(@PathVariable String message) {

        String response = chatClient
                .prompt(message)
                .call()
                .content();

        return ResponseEntity.ok(response);
    }
}
