package com.example.User.Model.Card;

import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;

@Document(collection = "Cards")
public class PhysicalCard extends Card{
    @NotNull(message = "deliveryType  can't be null")
    private String deliveryType;
    @NotNull(message = "deliveryDate can't be null")
    private Date deliveryDate;
    @NotNull(message = "atm can't be null")
    private boolean atm;
    @NotNull(message = "tpe can't be null")
    private boolean tpe;

    private Date dateExp;

    public PhysicalCard() {
    }

    public PhysicalCard(String id, @NotNull(message = "card number can't be null") @Size(min = 8, max = 8, message = "card number must be 8 characters") String cardNumber, @NotNull(message = "card number can't be null") @Size(min = 3, max = 3, message = "card number must be 8 characters") String cvv, @NotNull(message = "balance can't be null") float balance, @NotNull(message = "cardPlan can't be null") String cardPlan, @NotNull(message = "onlinePayment can't be null") boolean onlinePayment, @NotNull(message = "accountID can't be null") String accountID, boolean status, @NotNull(message = "deliveryType  can't be null") String deliveryType, @NotNull(message = "deliveryDate can't be null") Date deliveryDate, @NotNull(message = "atm can't be null") boolean atm, @NotNull(message = "tpe can't be null") boolean tpe, Date dateExp) {
        super(id, cardNumber, cvv, balance, cardPlan, onlinePayment, accountID, status);
        this.deliveryType = deliveryType;
        this.deliveryDate = deliveryDate;
        this.atm = atm;
        this.tpe = tpe;
        this.dateExp = dateExp;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public boolean getAtm() {
        return atm;
    }

    public boolean getTpe() {
        return tpe;
    }

    public Date getDateExp() {
        return dateExp;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public void setAtm(boolean atm) {
        this.atm = atm;
    }

    public void setTpe(boolean tpe) {
        this.tpe = tpe;
    }

    public void setDateExp(Date dateExp) {
        this.dateExp = dateExp;
    }
}
