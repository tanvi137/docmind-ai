package com.tanvi.docmindai.controller;

import com.tanvi.docmindai.service.DocumentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class UploadController {

    private final DocumentService documentService;

    public UploadController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadPdf(
            @RequestParam("file") MultipartFile file) {

        try {

            if (file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body("No file selected.");
            }

            String response = documentService.processPdf(file);

            return ResponseEntity.ok(response);

        } catch (Throwable t) {

            t.printStackTrace();

            return ResponseEntity.internalServerError()
                    .body(t.getMessage());
        }
    }
}