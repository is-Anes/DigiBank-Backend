package com.example.User.Model;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.JoinColumn;
import javax.persistence.MapsId;
import javax.persistence.OneToOne;
import javax.validation.constraints.*;
import java.util.Date;
import java.util.Random;

@Document(collection = "Account")
public class Account {
    @Id
    private ObjectId id;

    @NotBlank
    @NotNull(message = "Account number can't be null")
    @Size(min = 8, max = 8, message = "Account number must be 8 characters")
    private String accountNumber;

    @NotBlank
    @NotNull(message = "Balance cannot be negative")
    private float balance;

    @OneToOne
    @MapsId
    @JoinColumn(name= "user_id")
    private User user;



    //constructor with no
    public Account() {
    }

    public Account(ObjectId id, @NotBlank @NotNull(message = "Account number can't be null") @Size(min = 8, max = 8, message = "Account number must be 8 characters") String accountNumber, @NotBlank @NotNull(message = "Balance cannot be negative") float balance, User user) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.user = user;
    }

    //GETTERS
    public ObjectId getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public float getBalance() {
        return balance;
    }

    public User getUser() { return user; }

    //SETTERS


    public void setId(ObjectId id) {
        this.id = id;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public void setUser(User user) { this.user = user; }
}
