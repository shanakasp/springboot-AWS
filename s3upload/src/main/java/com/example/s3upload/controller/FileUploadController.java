package com.example.s3upload.controller;

import com.example.s3upload.service.S3Service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    private final S3Service s3Service;

    public FileUploadController(S3Service s3Service) {
        this.s3Service = s3Service;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body(
                Map.of("error", "Please select a file to upload.")
            );
        }
        try {
            String fileUrl = s3Service.uploadFile(file);
            return ResponseEntity.ok(Map.of(
                "message", "File uploaded successfully!",
                "url", fileUrl,
                "fileName", file.getOriginalFilename(),
                "size", file.getSize()
            ));
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(
                Map.of("error", "Failed to upload file: " + e.getMessage())
            );
        }
    }

    @DeleteMapping("/delete/{fileName}")
    public ResponseEntity<?> deleteFile(@PathVariable String fileName) {
        try {
            s3Service.deleteFile(fileName);
            return ResponseEntity.ok(Map.of("message", "File deleted successfully!"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                Map.of("error", "Failed to delete file: " + e.getMessage())
            );
        }
    }
}
