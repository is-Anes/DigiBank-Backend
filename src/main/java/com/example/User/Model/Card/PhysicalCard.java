package com.example.User.Model.Card;

import io.swagger.annotations.ApiModelProperty;
import org.springframework.data.annotation.Id;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;

public class PhysicalCard {
    @Id
    private int id;

    @ApiModelProperty(notes="Card Number", name = "CardNumber", required = true)
    @NotNull(message = "card number can't be null")
    private int cardNumber;


    private String color;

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

    @NotNull(message = "delivery type is a need")
    private String deliveryType;

    @NotNull(message = "Delevery Address")
    private String deliveryAddress;

    @ApiModelProperty(notes="Experation Date", name = "date", required = true)
    private Date dateExp;


    @ApiModelProperty(notes="The Card tpe", name = "tpe", required = true)
    private boolean tpe;

    @ApiModelProperty(notes="the card ATM", name = "atm", required = true)
    private boolean atm;

    @NotNull(message = "status")
    private boolean status;

    public PhysicalCard() {
    }

    public PhysicalCard(int id,String color, boolean status,Date dateExp, @NotNull(message = "card number can't be null") int cardNumber, @NotNull(message = "card number can't be null") int cvv, String type, @NotNull(message = "balance can't be null") float balance, @NotNull(message = "cardPlan can't be null") String cardPlan, @NotNull(message = "onlinePayment can't be null") boolean onlinePayment, @NotNull(message = "delivery type is a need") String deliveryType, @NotNull(message = "Delevery Address") String deliveryAddress, boolean tpe, boolean atm) {
        this.id = id;
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.type = type;
        this.balance = balance;
        this.cardPlan = cardPlan;
        this.onlinePayment = onlinePayment;
        this.deliveryType = deliveryType;
        this.deliveryAddress = deliveryAddress;
        this.tpe = tpe;
        this.atm = atm;
        this.dateExp = dateExp;
        this.status = status;
        this.color = color;
    }

    public int getId() {
        return id;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Date getDateExp(){
        return dateExp;
    }

    public void setDateExp(Date dateExp) {
        this.dateExp = dateExp;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(int cardNumber) {
        this.cardNumber = cardNumber;
    }

    public int getCvv() {
        return cvv;
    }

    public void setCvv(int cvv) {
        this.cvv = cvv;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public String getCardPlan() {
        return cardPlan;
    }

    public void setCardPlan(String cardPlan) {
        this.cardPlan = cardPlan;
    }

    public boolean isOnlinePayment() {
        return onlinePayment;
    }

    public void setOnlinePayment(boolean onlinePayment) {
        this.onlinePayment = onlinePayment;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public boolean isTpe() {
        return tpe;
    }

    public void setTpe(boolean tpe) {
        this.tpe = tpe;
    }

    public boolean isAtm() {
        return atm;
    }

    public void setAtm(boolean atm) {
        this.atm = atm;
    }
}
