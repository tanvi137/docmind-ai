package com.tanvi.docmindai.controller;

import com.tanvi.docmindai.dto.ChatRequest;
import com.tanvi.docmindai.dto.ChatResponse;
import com.tanvi.docmindai.dto.DocumentChatRequest;
import com.tanvi.docmindai.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String answer = chatService.askQuestion(request.getQuestion());

        return new ChatResponse(answer);
    }

    @PostMapping("/document")
    public ChatResponse chatWithDocument(
            @RequestBody DocumentChatRequest request) {

        String answer = chatService.askQuestion(
                request.getDocumentId(),
                request.getQuestion()
        );

        return new ChatResponse(answer);
    }
}