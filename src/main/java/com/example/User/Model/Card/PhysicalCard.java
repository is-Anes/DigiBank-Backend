package com.example.User.Model.Card;

import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Size;
import java.util.Date;

@Document(collection = "Cards")
public class PhysicalCard extends Card{
    private String deliveryType;
    private Date deliveryDate;
    private boolean atm;
    private boolean tpe;
    private Date dateExp;

    public PhysicalCard() {
    }

    public PhysicalCard(String id, String cardNumber, @Size(min = 3, max = 3, message = "card number must be 8 characters") String cvv, float balance, String cardPlan, boolean onlinePayment, String accountID, boolean status, String deliveryType, Date deliveryDate, boolean atm, boolean tpe, Date dateExp) {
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
