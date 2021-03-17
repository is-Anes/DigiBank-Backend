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
    public final Path root = Paths.get("/Users/macbookpro/Downloads");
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
    public void save(MultipartFile file) {
        try {
            String uploadDir = "/Users/macbookpro/Downloads/Developer/Uploads/";
            String filename = "Avatar";
            String extension = FilenameUtils.getExtension(file.getOriginalFilename());
            Path saveTO = Paths.get(uploadDir + filename + "." + extension);
            byte[] bytes = file.getBytes();
            Files.write(saveTO, bytes);
//            Files.copy(file.getInputStream(), saveTO);
        } catch (Exception e) {
            throw new RuntimeException("Could not store the file. Error: " + e.getMessage());
        }
    }
}
