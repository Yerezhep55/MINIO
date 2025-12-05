package com.example.datalake.model;

import java.util.List;

public class UploadResponse {

    private String bucket;
    private List<String> files;
    private String message;

    public UploadResponse(String bucket, List<String> files, String message) {
        this.bucket = bucket;
        this.files = files;
        this.message = message;
    }

    public String getBucket() {
        return bucket;
    }

    public List<String> getFiles() {
        return files;
    }

    public String getMessage() {
        return message;
    }
}
