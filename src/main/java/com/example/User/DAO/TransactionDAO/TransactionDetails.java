package com.example.User.DAO.TransactionDAO;

public class TransactionDetails {

    private String idTransaction;

    private float amountTransaction;

    private String idSender;

    private String firstNameSender;

    private String lastNameSender;

    private String avatarSender;

    private String idReceiver;

    private String firstNameReceiver;

    private String lastNameReceiver;

    private String avatarReceiver;

    public TransactionDetails() {
    }

    public TransactionDetails(String idTransaction, float amountTransaction, String idSender, String firstNameSender, String lastNameSender, String avatarSender, String idReceiver, String firstNameReceiver, String lastNameReceiver, String avatarReceiver) {
        this.idTransaction = idTransaction;
        this.amountTransaction = amountTransaction;
        this.idSender = idSender;
        this.firstNameSender = firstNameSender;
        this.lastNameSender = lastNameSender;
        this.avatarSender = avatarSender;
        this.idReceiver = idReceiver;
        this.firstNameReceiver = firstNameReceiver;
        this.lastNameReceiver = lastNameReceiver;
        this.avatarReceiver = avatarReceiver;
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

    public String getFirstNameSender() {
        return firstNameSender;
    }

    public void setFirstNameSender(String firstNameSender) {
        this.firstNameSender = firstNameSender;
    }

    public String getLastNameSender() {
        return lastNameSender;
    }

    public void setLastNameSender(String lastNameSender) {
        this.lastNameSender = lastNameSender;
    }

    public String getAvatarSender() {
        return avatarSender;
    }

    public void setAvatarSender(String avatarSender) {
        this.avatarSender = avatarSender;
    }

    public String getFirstNameReceiver() {
        return firstNameReceiver;
    }

    public void setFirstNameReceiver(String firstNameReceiver) {
        this.firstNameReceiver = firstNameReceiver;
    }

    public String getLastNameReceiver() {
        return lastNameReceiver;
    }

    public void setLastNameReceiver(String lastNameReceiver) {
        this.lastNameReceiver = lastNameReceiver;
    }

    public String getAvatarReceiver() {
        return avatarReceiver;
    }

    public void setAvatarReceiver(String avatarReceiver) {
        this.avatarReceiver = avatarReceiver;
    }

    public String getIdSender() {
        return idSender;
    }

    public void setIdSender(String idSender) {
        this.idSender = idSender;
    }

    public String getIdReceiver() {
        return idReceiver;
    }

    public void setIdReceiver(String idReceiver) {
        this.idReceiver = idReceiver;
    }
}
