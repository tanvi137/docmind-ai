package com.tanvi.docmindai.model;

public class DocumentInfo {

    private String fileName;
    private String uploadTime;

    public DocumentInfo() {
    }

    public DocumentInfo(String fileName, String uploadTime) {
        this.fileName = fileName;
        this.uploadTime = uploadTime;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(String uploadTime) {
        this.uploadTime = uploadTime;
    }
}
