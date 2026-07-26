package com.tanvi.docmindai.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class EmbeddingService {

    private final VectorStore vectorStore;

    public EmbeddingService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void saveChunks(List<String> chunks, String fileName) {

        for (String chunk : chunks) {

            Map<String, Object> metadata = new HashMap<>();
            metadata.put("fileName", fileName);
            metadata.put("uploadedAt", LocalDateTime.now().toString());

            Document document = new Document(chunk, metadata);

            vectorStore.add(List.of(document));

            System.out.println("=================================");
            System.out.println("Stored chunk from: " + fileName);
            System.out.println("Metadata: " + metadata);
            System.out.println("=================================");
        }

        System.out.println();
        System.out.println("=================================");
        System.out.println("All chunks stored successfully!");
        System.out.println("=================================");
        System.out.println();
    }
}
