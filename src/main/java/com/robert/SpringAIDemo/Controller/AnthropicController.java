package com.robert.SpringAIDemo.Controller;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/anthropic")
@CrossOrigin("*")
public class AnthropicController {

    private AnthropicChatModel anthropicChatModel;

    public AnthropicController(AnthropicChatModel anthropicChatModel) {
        this.anthropicChatModel = anthropicChatModel;
    }

    public ResponseEntity<String> getAnswerFromAI(@PathVariable String message) {

        String response = anthropicChatModel.call(message);

        return ResponseEntity.ok(response);
    }
}
