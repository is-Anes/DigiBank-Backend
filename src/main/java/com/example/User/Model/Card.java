package com.example.User.Model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Size;
import java.util.Date;

@Document(collection = "Cards")
public class Card {
    @Id
    private String id;

    @NotBlank
    @NotNull(message = "card number can't be null")
    @Size(min = 8, max = 8, message = "card number must be 8 characters")
    private String cardNumber;


    @NotBlank
    @NotNull(message = "card number can't be null")
    @Size(min = 3, max = 3, message = "card number must be 8 characters")
    private String cvv;


    @NotBlank
    @NotNull(message = "Physical or Virtual")
    private String type;

    @DateTimeFormat(pattern="MM/dd/yyyy")
    @NotNull(message = "birthdate cannot be null and should be MM/dd/yyyy") @Past
    private Date dateExp;

    private Account account;

    private boolean status;

    private boolean tpe;

    private boolean atm;

    private boolean onlinePayment;

    public Card() {
    }

    public Card(String id, String cardNumber, String cvv,String type, Date dateExp,Account account , boolean status, boolean tpe, boolean atm, boolean onlinePayment) {
        this.id = id;
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.type = type;
        this.dateExp = dateExp;
        this.account = account;
        this.status = status;
        this.tpe = tpe;
        this.atm = atm;
        this.onlinePayment = onlinePayment;
    }




    // GETTERS

    public String getId() {
        return id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCvv() {
        return cvv;
    }

    public String getType() {
        return type;
    }

    public Date getDateExp() {
        return dateExp;
    }

    public boolean isStatus() {
        return status;
    }

    public boolean isTpe() {
        return tpe;
    }

    public boolean isAtm() {
        return atm;
    }

    public boolean isOnlinePayment() {
        return onlinePayment;
    }

    public Account getAccount() {
        return account;
    }





    // SETTERS







    public void setId(String id) {
        this.id = id;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDateExp(Date dateExp) {
        this.dateExp = dateExp;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setTpe(boolean tpe) {
        this.tpe = tpe;
    }

    public void setAtm(boolean atm) {
        this.atm = atm;
    }

    public void setOnlinePayment(boolean onlinePayment) {
        this.onlinePayment = onlinePayment;
    }

    public void setAccount(Account account) {
        this.account = account;
    }
}
