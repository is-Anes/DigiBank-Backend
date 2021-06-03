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

@Document(collection = "Account")
public class VirtualCard {

    @Id
    private int id;

    @ApiModelProperty(notes="Card Number", name = "CardNumber", required = true)
    @NotNull(message = "card number can't be null")
    private int cardNumber;



    @ApiModelProperty(notes="Cvv of the Card", name = "CVV", required = true)
    @NotNull(message = "card number can't be null")
    private int cvv;

    private String type;


    @ApiModelProperty(notes="Balance to insert in card ", name = "Balance", required = true)
    @NotNull(message = "balance can't be null")
    private float balance;

    @NotNull(message = "cardPlan can't be null")
    private String cardPlan;

    @NotNull(message = "onlinePayment can't be null")
    private boolean onlinePayment;


    @ApiModelProperty(notes="The Card status if it's active or freezed", name = "Status", required = true)
    private boolean status;


    @ApiModelProperty(notes="Experation Date", name = "date", required = true)
    private Date dateExp;

    @ApiModelProperty(notes="Card Name", name = "Card Name", required = true)
    private String cardName;

    public VirtualCard() {
    }

    public VirtualCard(int id,Date dateExp,String cardName, String type, @NotNull(message = "card number can't be null") @Size(min = 8, max = 8, message = "card number must be 8 characters") int cardNumber, @NotNull(message = "card number can't be null") @Size(min = 3, max = 3, message = "card number must be 8 characters") int cvv, @NotNull(message = "balance can't be null") float balance, @NotNull(message = "cardPlan can't be null") String cardPlan, @NotNull(message = "onlinePayment can't be null") boolean onlinePayment, boolean status) {
        this.id = id;
        this.type = type;
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.balance = balance;
        this.cardPlan = cardPlan;
        this.onlinePayment = onlinePayment;
        this.status = status;
        this.dateExp = dateExp;
        this.cardName= cardName;
    }

// GETTERS

    public int getId() {
        return id;
    }

    public Date getDateExp() {
        return dateExp;
    }

    public void setDateExp(Date dateExp) {
        this.dateExp = dateExp;
    }

    public String getCardName() {
        return cardName;
    }

    public String getType() { return  type;}

    public int getCardNumber() {
        return cardNumber;
    }

    public int getCvv() {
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


    // SETTERS


    public void setId(int id) {
        this.id = id;
    }


    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public void setType(String type){ this.type = type;}

    public void setCardNumber(int cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setCvv(int cvv) {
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


}

