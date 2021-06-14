package com.example.User.DAO.TransactionDAO;

import java.util.ArrayList;
import java.util.Date;

public class TransactionDAO {
    private Date date;
    private ArrayList <TransactionDetails> transactionDetails;

    public TransactionDAO() {
    }

    public TransactionDAO(Date date, ArrayList<TransactionDetails> transactionDetails) {
        this.date = date;
        this.transactionDetails = transactionDetails;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public ArrayList<TransactionDetails> getTransactionDetails() {
        return transactionDetails;
    }

    public void setTransactionDetails(ArrayList<TransactionDetails> transactionDetails) {
        this.transactionDetails = transactionDetails;
    }
}
