package com.example.User.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.apache.commons.io.FilenameUtils;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
@Service
public class FilesStorageServiceImpl implements FilesStorageService{
    public final Path root = Paths.get("/");
    @Override
    public void init() {
        try {
            Files.createDirectory(root);
            System.out.println("Initialized Root : "+root);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize folder for upload!");
        }

    }

    @Override
    public Path save(MultipartFile file, String uploadDir, String filename) {
        try {
            String extension = FilenameUtils.getExtension(file.getOriginalFilename());
            Path saveTO = Paths.get(uploadDir + filename + "." + extension);
            byte[] bytes = file.getBytes();
           return Files.write(saveTO, bytes);
//            Files.copy(file.getInputStream(), saveTO);
        } catch (Exception e) {
            throw new RuntimeException("Could not store the file. Error: " + e.getMessage());
        }
    }
}
