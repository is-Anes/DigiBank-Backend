package com.example.User.Model.Card;

import com.example.User.Model.Card.Card;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;

@Document(collection = "Cards")
public class CardVirtual extends Card {


    private Date limiteToTime;

    @NotNull(message = "subBalance number can't be null")
    private float subBalance;

    private float depenses;




    public CardVirtual() {
    }

    public CardVirtual(String id, @NotNull(message = "card number can't be null") @Size(min = 8, max = 8, message = "card number must be 8 characters") String cardNumber, @NotNull(message = "card number can't be null") @Size(min = 3, max = 3, message = "card number must be 8 characters") String cvv, @NotNull(message = "balance can't be null") float balance, @NotNull(message = "cardPlan can't be null") String cardPlan, @NotNull(message = "onlinePayment can't be null") boolean onlinePayment, @NotNull(message = "accountID can't be null") String accountID, boolean status, Date limiteToTime, @NotNull(message = "subBalance number can't be null") float subBalance, float depenses) {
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
