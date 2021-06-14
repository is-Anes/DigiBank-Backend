package com.example.User.DAO;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;

public class UpdateUserInfoDAO {
    private String address;

    private String email;

    private String firstName;

    private String lastName;

    private String avatar;
    private MultipartFile[] files;


    public UpdateUserInfoDAO() {
    }

    public UpdateUserInfoDAO(String address, String email, String firstName, String lastName, String avatar, MultipartFile[] files) {
        this.address = address;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.avatar = avatar;
        this.files = files;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public MultipartFile[] getFiles() {
        return files;
    }

    public void setFiles(MultipartFile[] files) {
        this.files = files;
    }
}
