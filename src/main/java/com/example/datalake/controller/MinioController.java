package com.example.datalake.controller;

import com.example.datalake.model.UploadResponse;
import com.example.datalake.service.MinioStorageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/minio")
public class MinioController {

    private final MinioStorageService storageService;

    private final String bucketName = "lab-bucket";

    public MinioController(MinioStorageService storageService) {
        this.storageService = storageService;
    }

    @GetMapping("/test")
    public String test() {
        return "OK";
    }

    @PostMapping("/upload-samples")
    public UploadResponse uploadSamples() throws Exception {
        List<String> files = storageService.uploadSampleFiles();
        return new UploadResponse(
                bucketName,
                files,
                "Файлы успешно загружены в бакет."
        );
    }
}
