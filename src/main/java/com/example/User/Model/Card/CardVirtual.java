package com.example.User.Model.Card;

import com.example.User.Model.Card.Card;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Size;
import java.util.Date;

@Document(collection = "Cards")
public class CardVirtual extends Card {

    private Date limiteToTime;

    private float subBalance;

    private float depenses;




    public CardVirtual() {
    }

    public CardVirtual(String id, String cardNumber, @Size(min = 3, max = 3, message = "card number must be 3 characters") String cvv, float balance, String cardPlan, boolean onlinePayment, String accountID, boolean status, Date limiteToTime, float subBalance, float depenses) {
        super(id, cardNumber, cvv, balance, cardPlan, onlinePayment, accountID, status);
        this.limiteToTime = limiteToTime;
        this.subBalance = subBalance;
        this.depenses = depenses;
    }

    public Date getLimiteToTime() {
        return limiteToTime;
    }

    public float getSubBalance() {
        return subBalance;
    }

    public float getDepenses() {
        return depenses;
    }



    public void setLimiteToTime(Date limiteToTime) {
        this.limiteToTime = limiteToTime;
    }

    public void setSubBalance(float subBalance) {
        this.subBalance = subBalance;
    }

    public void setDepenses(float depenses) {
        this.depenses = depenses;
    }


}
