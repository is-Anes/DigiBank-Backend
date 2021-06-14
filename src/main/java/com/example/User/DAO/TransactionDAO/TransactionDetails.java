package com.example.User.DAO.TransactionDAO;

public class TransactionDetails {

    private String idTransaction;

    private float amountTransaction;

    public TransactionDetails() {
    }

    public TransactionDetails(String idTransaction, float amountTransaction) {
        this.idTransaction = idTransaction;
        this.amountTransaction = amountTransaction;
    }

    public String getIdTransaction() {
        return idTransaction;
    }

    public void setIdTransaction(String idTransaction) {
        this.idTransaction = idTransaction;
    }

    public float getAmountTransaction() {
        return amountTransaction;
    }

    public void setAmountTransaction(float amountTransaction) {
        this.amountTransaction = amountTransaction;
    }
}
