package com.example.User.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
@Service
public interface FilesStorageService {
    public void init();
    public void save(MultipartFile file);
}
