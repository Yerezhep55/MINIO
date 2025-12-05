package com.example.datalake.service;

import io.minio.*;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class MinioStorageService {

    private final MinioClient minioClient;


    private final String bucketName = "lab-bucket";

    public MinioStorageService(MinioClient minioClient) {
        this.minioClient = minioClient;
    }

    public List<String> uploadSampleFiles() throws Exception {
        ensureBucket();

        List<String> uploaded = new ArrayList<>();


        String txtContent = "Hello from TXT file";
        uploadBytes("text.txt", txtContent.getBytes(StandardCharsets.UTF_8), "text/plain");
        uploaded.add("text.txt");


        String json = """
                {
                  "id": 1,
                  "name": "Sample JSON",
                  "ok": true
                }
                """;
        uploadBytes("data.json", json.getBytes(StandardCharsets.UTF_8), "application/json");
        uploaded.add("data.json");


        byte[] fakePng = "NOT_REAL_PNG_BUT_OK_FOR_LAB".getBytes(StandardCharsets.UTF_8);
        uploadBytes("image.png", fakePng, "image/png");
        uploaded.add("image.png");

        return uploaded;
    }

    private void ensureBucket() throws Exception {
        boolean exists = minioClient.bucketExists(
                BucketExistsArgs.builder().bucket(bucketName).build()
        );
        if (!exists) {
            minioClient.makeBucket(
                    MakeBucketArgs.builder().bucket(bucketName).build()
            );
        }
    }

    private void uploadBytes(String objectName, byte[] bytes, String contentType) throws Exception {
        try (ByteArrayInputStream bais = new ByteArrayInputStream(bytes)) {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(objectName)
                            .stream(bais, bytes.length, -1)
                            .contentType(contentType)
                            .build()
            );
        }
    }
}
