package com.tanvi.docmindai.service;

import com.tanvi.docmindai.dto.DocumentResponse;
import com.tanvi.docmindai.entity.DocumentEntity;
import com.tanvi.docmindai.repository.DocumentRepository;
import com.tanvi.docmindai.util.TextChunker;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DocumentService {

    private final EmbeddingService embeddingService;
    private final DocumentRepository documentRepository;

    public DocumentService(
            EmbeddingService embeddingService,
            DocumentRepository documentRepository
    ) {
        this.embeddingService = embeddingService;
        this.documentRepository = documentRepository;
    }

    public String processPdf(MultipartFile file) throws IOException {

        // Create uploads folder
        Path uploadPath = Paths.get("uploads").toAbsolutePath();

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Generate unique filename
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        // Save PDF
        Path savedPath = uploadPath.resolve(fileName);

        Files.copy(file.getInputStream(), savedPath);

        File savedFile = savedPath.toFile();

        System.out.println("==================================");
        System.out.println("PDF saved at:");
        System.out.println(savedFile.getAbsolutePath());
        System.out.println("==================================");

        // Read PDF
        PDDocument pdf = Loader.loadPDF(savedFile);

        PDFTextStripper stripper = new PDFTextStripper();
        String text = stripper.getText(pdf);

        pdf.close();

        System.out.println("✅ PDF text extracted successfully");
        System.out.println("Total characters: " + text.length());

        // Chunking Debug
        System.out.println("➡️ Calling TextChunker...");

        List<String> chunks = TextChunker.chunkText(text, 1000);

        System.out.println("✅ Returned from TextChunker");
        System.out.println("✅ Chunks created: " + chunks.size());

        System.out.println();
        System.out.println("========== TEXT CHUNKS ==========");

        int count = 1;

        for (String chunk : chunks) {
            System.out.println();
            System.out.println("Chunk " + count++);
            System.out.println("--------------------------------");
            System.out.println(chunk);
        }

        System.out.println("✅ Starting embedding generation...");

        // Store embeddings
        embeddingService.saveChunks(chunks, fileName);

        System.out.println("✅ Embeddings stored successfully.");

        // Save metadata
        DocumentEntity entity = new DocumentEntity();
        entity.setFileName(fileName);
        entity.setFileSize(file.getSize());
        entity.setChunkCount(chunks.size());
        entity.setUploadedAt(LocalDateTime.now());

        documentRepository.save(entity);

        System.out.println("✅ Metadata saved.");

        return "PDF processed successfully. Total chunks: " + chunks.size();
    }

    public List<DocumentResponse> getAllDocuments() {

        return documentRepository.findAll()
                .stream()
                .map(document -> new DocumentResponse(
                        document.getId(),
                        document.getFileName(),
                        document.getFileSize(),
                        document.getChunkCount(),
                        document.getUploadedAt()
                ))
                .toList();
    }

    public String deleteDocument(Long id) throws IOException {

        DocumentEntity document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        Path filePath = Paths.get("uploads").toAbsolutePath()
                .resolve(document.getFileName());

        Files.deleteIfExists(filePath);

        documentRepository.delete(document);

        return "Document deleted successfully.";
    }
}