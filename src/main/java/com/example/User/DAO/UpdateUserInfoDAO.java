package com.example.User.DAO;

public class UpdateUserInfoDAO {
    private String address;

    private String email;

    public UpdateUserInfoDAO() {
    }

    public UpdateUserInfoDAO(String address, String email) {
        this.address = address;
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
