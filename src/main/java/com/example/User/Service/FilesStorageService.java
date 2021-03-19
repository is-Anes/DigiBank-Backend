package com.example.User.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;

@Service
public interface FilesStorageService {
    public void init();
    public Path save(MultipartFile file, String uploadDir, String filename);
}
