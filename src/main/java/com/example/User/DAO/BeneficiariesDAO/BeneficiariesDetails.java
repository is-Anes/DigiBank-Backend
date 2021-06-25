package com.example.User.DAO.BeneficiariesDAO;

public class BeneficiariesDetails {

    private String accountNumber;
    private String branch;
    private String firstName;
    private String lastName;
    private String avatar;

    public BeneficiariesDetails() {
    }

    public BeneficiariesDetails(String accountNumber, String branch, String firstName, String lastName, String avatar) {
        this.accountNumber = accountNumber;
        this.branch = branch;
        this.firstName = firstName;
        this.lastName = lastName;
        this.avatar = avatar;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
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
