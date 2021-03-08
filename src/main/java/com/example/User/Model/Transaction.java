package com.example.User.Model;

import io.swagger.annotations.ApiModelProperty;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.util.Date;

@Document(collection = "Transactions")
public class Transaction {

    @Id
    private String id;

    @ApiModelProperty(notes="Sender's Account ID", name = "SENDER", required = true)
    private Account senderAccount;

    @ApiModelProperty(notes="Receiver's Account ID", name = "RECEIVER", required = true)
    private Account receiverAccount;

    @ApiModelProperty(notes="Transaction Date", name = "TranscationDate", required = true)
    @DateTimeFormat(pattern="MM/dd/yyyy")
    @NotNull(message = "birthdate cannot be null and should be MM/dd/yyyy")
    private Date transactionDate;

    @ApiModelProperty(notes="The Amount Of Money Sent", name = "AmountSent", required = true)
    @NotNull(message = "A transaction amount cannot be null")
    float amountSent;

    public Transaction() {
    }

    public Transaction(String id, Account senderAccount, Account receiverAccount, @NotNull(message = "birthdate cannot be null and should be MM/dd/yyyy") Date transactionDate, float amountSent) {
        this.id = id;
        this.senderAccount = senderAccount;
        this.receiverAccount = receiverAccount;
        this.transactionDate = transactionDate;
        this.amountSent = amountSent;
    }


    public String getId() { return id; }

    public Account getSenderAccount() {
        return senderAccount;
    }

    public Account getReceiverAccount() {
        return receiverAccount;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public float getAmountSent() {
        return amountSent;
    }

    public void setId(String id) { this.id = id; }

    public void setSenderAccount(Account senderAccount) {
        this.senderAccount = senderAccount;
    }

    public void setReceiverAccount(Account receiverAccount) {
        this.receiverAccount = receiverAccount;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public void setAmountSent(float amountSent) {
        this.amountSent = amountSent;
    }

}
