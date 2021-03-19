package com.example.User.Model.Card;
import io.swagger.annotations.ApiModelProperty;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Size;
import java.util.Date;

public class Card {

    @Id
    private String id;

    @ApiModelProperty(notes="Card Number", name = "CardNumber", required = true)
    @NotNull(message = "card number can't be null")
    @Size(min = 8, max = 8, message = "card number must be 8 characters")
    private String cardNumber;



    @ApiModelProperty(notes="Cvv of the Card", name = "CVV", required = true)
    @NotNull(message = "card number can't be null")
    @Size(min = 3, max = 3, message = "card number must be 8 characters")
    private String cvv;


    @ApiModelProperty(notes="Balance to insert in card ", name = "Balance", required = true)
    @NotNull(message = "balance can't be null")
    private float balance;

    @NotNull(message = "cardPlan can't be null")
    private String cardPlan;

    @NotNull(message = "onlinePayment can't be null")
    private boolean onlinePayment;

    @NotNull(message = "accountID can't be null")
    private String accountID;


    @ApiModelProperty(notes="The Card status if it's active or freezed", name = "Status", required = true)
    private boolean status;

    public Card() {
    }

    public Card(String id, @NotNull(message = "card number can't be null") @Size(min = 8, max = 8, message = "card number must be 8 characters") String cardNumber, @NotNull(message = "card number can't be null") @Size(min = 3, max = 3, message = "card number must be 8 characters") String cvv, @NotNull(message = "balance can't be null") float balance, @NotNull(message = "cardPlan can't be null") String cardPlan, @NotNull(message = "onlinePayment can't be null") boolean onlinePayment, @NotNull(message = "accountID can't be null") String accountID, boolean status) {
        this.id = id;
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.balance = balance;
        this.cardPlan = cardPlan;
        this.onlinePayment = onlinePayment;
        this.accountID = accountID;
        this.status = status;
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

    public float getBalance() {
        return balance;
    }

    public String getCardPlan() {
        return cardPlan;
    }

    public boolean getOnlinePayment() {
        return onlinePayment;
    }

    public boolean isStatus() {
        return status;
    }

    public String getAccountID() {
        return accountID;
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

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public void setCardPlan(String cardPlan) {
        this.cardPlan = cardPlan;
    }

    public void setOnlinePayment(boolean onlinePayment) {
        this.onlinePayment = onlinePayment;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setAccountID(String accountID) {
        this.accountID = accountID;
    }
}

