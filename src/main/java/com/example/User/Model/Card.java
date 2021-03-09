package com.example.User.Model;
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

@Document(collection = "Cards")
public class Card {
    @Id
    private String id;

    @ApiModelProperty(notes="Card Number", name = "CardNumber", required = true)
    @NotBlank
    @NotNull(message = "card number can't be null")
    @Size(min = 8, max = 8, message = "card number must be 8 characters")
    private String cardNumber;


    @NotBlank
    @ApiModelProperty(notes="Cvv of the Card", name = "CVV", required = true)
    @NotNull(message = "card number can't be null")
    @Size(min = 3, max = 3, message = "card number must be 8 characters")
    private String cvv;


    @ApiModelProperty(notes="Balance to insert in card ", name = "Balance", required = true)
    @NotNull(message = "card number can't be null")
    private float balance;


    @NotBlank
    @ApiModelProperty(notes="The Type Of the Card , Physical or Virtual", name = "CardType", required = true)
    @NotNull(message = "Physical or Virtual")
    private String type;

    @ApiModelProperty(notes="Expiration date of the card", name = "Expiration ", required = true)
    @DateTimeFormat(pattern="MM/dd/yyyy")
    @NotNull(message = "birthdate cannot be null and should be MM/dd/yyyy") @Past
    private Date dateExp;



    @ApiModelProperty(notes="The Card status if it's active or freezed", name = "Status", required = true)
    private boolean status;

    @ApiModelProperty(notes="TPE is Activated or not", name = "TPE", required = true)
    private boolean tpe;

    @ApiModelProperty(notes="ATM is Activated or not", name = "ATM", required = true)
    private boolean atm;

    @ApiModelProperty(notes="Online Payment is Activated or not", name = "OnlinePayment", required = true)
    private boolean onlinePayment;

    public Card() {
    }

    public Card(String id, @NotBlank @NotNull(message = "card number can't be null") @Size(min = 8, max = 8, message = "card number must be 8 characters") String cardNumber, @NotBlank @NotNull(message = "card number can't be null") @Size(min = 3, max = 3, message = "card number must be 8 characters") String cvv, @NotNull(message = "card number can't be null") float balance, @NotBlank @NotNull(message = "Physical or Virtual") String type, @NotNull(message = "birthdate cannot be null and should be MM/dd/yyyy") @Past Date dateExp, boolean status, boolean tpe, boolean atm, boolean onlinePayment) {
        this.id = id;
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.balance = balance;
        this.type = type;
        this.dateExp = dateExp;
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

    public float getBalance() {
        return balance;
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

    public void setBalance(float balance) {
        this.balance = balance;
    }
}
