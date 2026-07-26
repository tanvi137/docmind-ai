package com.tanvi.docmindai.service;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import com.tanvi.docmindai.memory.ConversationMemory;

@Service
public class AIChatService {

    private final VectorStore vectorStore;
    private final ChatClient chatClient;
    private final ConversationMemory memory;

    public AIChatService(
            VectorStore vectorStore,
            ChatClient.Builder chatClientBuilder,
            ConversationMemory memory) {

        this.vectorStore = vectorStore;
        this.chatClient = chatClientBuilder.build();
        this.memory = memory;
    }

    public String askQuestion(String question) {

        // Save user message
        memory.addUserMessage(question);

        System.out.println("=================================");
        System.out.println("Question: " + question);
        System.out.println("Searching Vector Database...");
        System.out.println("=================================");

        List<Document> documents = vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(question)
                        .topK(5)
                        .build());

        if (documents == null || documents.isEmpty()) {
            return "I couldn't find that information in the uploaded documents.";
        }

        StringBuilder context = new StringBuilder();
        StringBuilder sources = new StringBuilder();

        int i = 1;

        for (Document document : documents) {

            System.out.println("Chunk " + i++);
            System.out.println(document.getText());
            System.out.println("---------------------------");

            context.append(document.getText()).append("\n\n");

            Object file = document.getMetadata().get("fileName");
            if (file != null) {
                sources.append("• ").append(file).append("\n");
            }
        }

        String prompt = """
                You are an intelligent PDF assistant.

                Previous Conversation:
                %s

                Context:
                %s

                Rules:
                - Answer ONLY using the context.
                - If the answer is not present, reply:
                  "I couldn't find that information in the uploaded documents."

                User Question:
                %s
                """.formatted(
                memory.getConversation(),
                context.toString(),
                question);

        String answer = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        memory.addAssistantMessage(answer);

        if (!sources.isEmpty()) {
            answer += "\n\nSources:\n" + sources;
        }

        return answer;
    }

    public void clearMemory() {
        memory.clear();
    }
}
