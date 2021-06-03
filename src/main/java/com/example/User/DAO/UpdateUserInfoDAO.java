package com.example.User.DAO;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;

public class UpdateUserInfoDAO {
    private String address;

    private String email;

    private String firstName;

    private String lastName;

    private String avatar;


    public UpdateUserInfoDAO() {
    }

    public UpdateUserInfoDAO(String address, String email, String firstName, String lastName, String avatar) {
        this.address = address;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.avatar = avatar;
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
}
