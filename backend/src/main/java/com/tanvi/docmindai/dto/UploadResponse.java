package com.tanvi.docmindai.dto;

public class UploadResponse {

    private String fileName;
    private long fileSize;
    private String message;

    public UploadResponse(String fileName, long fileSize, String message) {
        this.fileName = fileName;
        this.fileSize = fileSize;
        this.message = message;
    }

    public String getFileName() {
        return fileName;
    }

    public long getFileSize() {
        return fileSize;
    }

    public String getMessage() {
        return message;
    }
}
