package com.example.User.DAO;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;

public class UpdateUserInfoDAO {
    private String address;

    private String email;

    private String avatar;


    public UpdateUserInfoDAO() {
    }

    public UpdateUserInfoDAO(String address, String email, String  avatar) {
        this.address = address;
        this.email = email;
        this.avatar = avatar;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
