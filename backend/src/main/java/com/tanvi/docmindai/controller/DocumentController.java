package com.tanvi.docmindai.controller;

import java.io.IOException;
import java.util.List;

import com.tanvi.docmindai.dto.DocumentResponse;
import com.tanvi.docmindai.dto.UploadResponse;
import com.tanvi.docmindai.service.DocumentService;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public UploadResponse uploadDocument(
            @RequestParam("file") MultipartFile file) throws IOException {

        String message = documentService.processPdf(file);

        return new UploadResponse(
                file.getOriginalFilename(),
                file.getSize(),
                message
        );
    }

    @GetMapping
    public List<DocumentResponse> getAllDocuments() {
        return documentService.getAllDocuments();
    }

    @DeleteMapping("/{id}")
    public String deleteDocument(@PathVariable Long id) throws IOException {
        return documentService.deleteDocument(id);
    }
}