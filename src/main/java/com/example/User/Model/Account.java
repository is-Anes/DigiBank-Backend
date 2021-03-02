package com.example.User.Model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;
import javax.validation.constraints.*;
import java.util.Date;
import java.util.Random;

@Document(collection = "Account")
public class Account {
    @Id
    private String id;

    @NotBlank
    @NotNull(message = "Account number can't be null")
    @Size(min = 8, max = 8, message = "Account number must be 8 characters")
    private String accountNumber;

    @NotBlank
    @NotNull(message = "Balance cannot be negative")
    private float balance;



    //constructor with no
    public Account() {
    }

    // CONSTRUCTOR PARAM
    public Account(String id, @NotBlank @NotNull(message = "firstName cannot be null") @Size(min = 3, max = 20, message = "firstName must be between 3 and 20 characters") String firstName, @NotBlank @NotNull(message = "Lastname cannot be null") @Size(min = 3, max = 20, message = "lastName must be between 3 and 20 characters") String lastName, @NotBlank @NotNull(message = "Country cannot be null") @Size(min = 3, max = 20, message = "Country must be between 3 and 20 characters") String country, @NotBlank @NotNull(message = "PhoneNumber cannot be null") @Size(min = 8, max = 8, message = "phoneNumber must 8 numbers") String phoneNumber, @NotBlank @NotNull(message = "address cannot be null") @Size(min = 3, max = 20, message = "address must be between 3 and 50 characters") String address, @NotBlank @Size(max = 50) @Email(message = "Email should be valid") String email, @NotBlank @NotNull(message = "Password cannot be null") String password, @NotNull(message = "Password cannot be null and should be MM/dd/yyyy") @Past Date birthDate, @NotBlank @NotNull(message = "CIN cannot be null") @Size(min = 8, max = 8, message = "CIN must be 8 characters") String cin, boolean phoneVerified, boolean mailVerified, boolean acountVerified, String avatar, String codePIN) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }


    //GETTERS
    public String getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public float getBalance() {
        return balance;
    }







    //SETTERS


    public void setId(String id) {
        this.id = id;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }



}
