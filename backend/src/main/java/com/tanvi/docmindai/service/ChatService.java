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
public class ChatService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    private final DocumentRepository documentRepository;

    public ChatService(
            ChatClient.Builder builder,
            VectorStore vectorStore,
            DocumentRepository documentRepository
    ) {
        this.chatClient = builder.build();
        this.vectorStore = vectorStore;
        this.documentRepository = documentRepository;
    }

    // Search across all uploaded documents
    public String askQuestion(String question) {

        List<Document> documents = vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(question)
                        .topK(10)
                        .build()
        );

        return generateAnswer(documents, question);
    }

    // Search only within one selected document
    public String askQuestion(Long documentId, String question) {

        DocumentEntity entity = documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        String fileName = entity.getFileName();

        List<Document> documents = vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(fileName + " " + question)
                        .topK(10)
                        .build()
        );

        return generateAnswer(documents, question);
    }

    private String generateAnswer(List<Document> documents, String question) {

        if (documents == null || documents.isEmpty()) {
            return "I couldn't find that information in the uploaded documents.";
        }

        String context = documents.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n\n"));

        String prompt = """
You are DocMind AI.

Use ONLY the document context below to answer.

Rules:
1. If the answer is present in the context, answer clearly.
2. If the user asks for a summary, provide a concise summary using the context.
3. If the user asks about names, signatures, dates, registration numbers, or other details, search the entire context before answering.
4. If the answer is not available in the context, reply exactly:
"I couldn't find that information in the uploaded documents."

DOCUMENT CONTEXT:
%s

QUESTION:
%s
""".formatted(context, question);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
