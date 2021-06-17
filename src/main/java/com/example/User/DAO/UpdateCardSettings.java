package com.example.User.DAO;

public class UpdateCardSettings {
    private  int index;

    private String type;

    private boolean atm;

    private boolean tpe;

    private boolean onlinePayment;

    public UpdateCardSettings() {
    }

    public UpdateCardSettings(int index, String type, boolean atm, boolean tpe, boolean onlinePayment) {
        this.index = index;
        this.type = type;
        this.atm = atm;
        this.tpe = tpe;
        this.onlinePayment = onlinePayment;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isAtm() {
        return atm;
    }

    public void setAtm(boolean atm) {
        this.atm = atm;
    }

    public boolean isTpe() {
        return tpe;
    }

    public void setTpe(boolean tpe) {
        this.tpe = tpe;
    }

    public boolean isOnlinePayment() {
        return onlinePayment;
    }

    public void setOnlinePayment(boolean onlinePayment) {
        this.onlinePayment = onlinePayment;
    }
}
