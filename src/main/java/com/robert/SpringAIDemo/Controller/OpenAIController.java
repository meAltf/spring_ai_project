package com.robert.SpringAIDemo.Controller;

import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/openai")
@CrossOrigin("*")
@RestController
public class OpenAIController {

    private OpenAiChatModel openAiChatModel;

    public OpenAIController(OpenAiChatModel openAiChatModel) {
        this.openAiChatModel = openAiChatModel;
    }

    public ResponseEntity<String> getAnswerFromAI(@PathVariable String message) {

        String response = openAiChatModel.call(message);

        return ResponseEntity.ok(response);
    }
}
