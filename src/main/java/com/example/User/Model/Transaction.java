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
    private String senderAccountNumber;

    @ApiModelProperty(notes="Receiver's Account ID", name = "RECEIVER", required = true)
    private String receiverAccountNumber;



    @ApiModelProperty(notes="The Amount Of Money Sent", name = "AmountSent", required = true)
    @NotNull(message = "A transaction amount cannot be null")
    float amountSent;

    private  Date createdAt;

    public Transaction() {
    }

    public Transaction(String id, String senderAccountNumber, String receiverAccountNumber, @NotNull(message = "A transaction amount cannot be null") float amountSent, Date createdAt) {
        this.id = id;
        this.senderAccountNumber = senderAccountNumber;
        this.receiverAccountNumber = receiverAccountNumber;
        this.amountSent = amountSent;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSenderAccountNumber() {
        return senderAccountNumber;
    }

    public void setSenderAccountNumber(String senderAccountNumber) {
        this.senderAccountNumber = senderAccountNumber;
    }

    public String getReceiverAccountNumber() {
        return receiverAccountNumber;
    }

    public void setReceiverAccountNumber(String receiverAccountNumber) {
        this.receiverAccountNumber = receiverAccountNumber;
    }

    public float getAmountSent() {
        return amountSent;
    }

    public void setAmountSent(float amountSent) {
        this.amountSent = amountSent;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
