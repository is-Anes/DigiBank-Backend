package com.example.User.Model;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import javax.persistence.JoinColumn;
import javax.persistence.MapsId;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.validation.constraints.*;
import java.util.ArrayList;

@Document(collection = "Account")
public class Account {
    @Id
    private String id;

    @ApiModelProperty(notes="The number of the account", name = "Account Number", required = true)
    @NotNull(message = "Account number can't be null")
    private String accountNumber;

    @ApiModelProperty(notes="Account's Balance", name = "Balance", required = true)
    @NotNull(message = "Balance must be inserted !")
    private float balance;

    @NotNull(message = "Branch ID must be inserted !")
    private String branch;

    @OneToOne
    @MapsId
    @JoinColumn(name= "user_id")
    @ApiModelProperty(notes="The Owner Of the Account", name = "Account's owner", required = true)
    private String user;

    @OneToMany
    @MapsId
    @ApiModelProperty(notes="Cards associated with the account", name = "cards", required = true)
    private ArrayList card;

    private ArrayList beneficiaries;

    //constructor with no
    public Account() {
    }

    public Account(String id, @NotNull(message = "Account number can't be null") @Size(min = 8, max = 8, message = "Account number must be 8 characters") String accountNumber, @NotNull(message = "Balance must be inserted !") float balance, @NotNull(message = "Branch ID must be inserted !") String branch, String user, ArrayList card, ArrayList beneficiaries) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.branch = branch;
        this.user = user;
        this.card = card;
        this.beneficiaries= beneficiaries;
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

    public String getBranch() {
        return branch;
    }

    public String getUser() {
        return user;
    }

    public ArrayList getCard() {
        return card;
    }

    public ArrayList getBeneficiaries(){ return beneficiaries;}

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

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public void setCard(ArrayList card) {
        this.card = card;
    }

    public void setBeneficiaries(ArrayList beneficiaries){this.beneficiaries= beneficiaries;}
}
