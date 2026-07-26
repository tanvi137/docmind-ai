package com.tanvi.docmindai.memory;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ConversationMemory {

    private final List<String> history = new ArrayList<>();

    public void addUserMessage(String message) {
        history.add("User: " + message);
    }

    public void addAssistantMessage(String message) {
        history.add("Assistant: " + message);
    }

    public String getConversation() {
        return String.join("\n", history);
    }

    public void clear() {
        history.clear();
    }
}
