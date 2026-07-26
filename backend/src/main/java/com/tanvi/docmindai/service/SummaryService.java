package com.tanvi.docmindai.service;

import com.tanvi.docmindai.entity.DocumentEntity;
import com.tanvi.docmindai.repository.DocumentRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SummaryService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    private final DocumentRepository documentRepository;

    public SummaryService(
            ChatClient.Builder builder,
            VectorStore vectorStore,
            DocumentRepository documentRepository
    ) {
        this.chatClient = builder.build();
        this.vectorStore = vectorStore;
        this.documentRepository = documentRepository;
    }

    public String summarizeDocument(Long id) {

        DocumentEntity document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        List<Document> chunks = vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(document.getFileName())
                        .topK(20)
                        .build()
        );

        if (chunks == null || chunks.isEmpty()) {
            return "No content found for this document.";
        }

        String content = chunks.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n\n"));

        String prompt = """
                You are an AI assistant.

                Summarize the following document in simple English.

                Keep the summary between 150 and 250 words.

                DOCUMENT:

                %s
                """.formatted(content);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
