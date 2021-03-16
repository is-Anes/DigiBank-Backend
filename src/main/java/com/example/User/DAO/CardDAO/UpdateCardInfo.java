package com.example.User.DAO.CardDAO;

public class UpdateCardInfo {
    private boolean status;
    private boolean tpe;
    private boolean atm;
    private boolean onlinePayment;

    public UpdateCardInfo() {
    }

    public UpdateCardInfo(boolean status, boolean tpe, boolean atm, boolean onlinePayment) {
        this.status = status;
        this.tpe = tpe;
        this.atm = atm;
        this.onlinePayment = onlinePayment;
    }

    public boolean getStatus() {
        return status;
    }

    public boolean getTpe() {
        return tpe;
    }

    public boolean getAtm() {
        return atm;
    }

    public boolean getOnlinePayment() {
        return onlinePayment;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setTpe(boolean tpe) {
        this.tpe = tpe;
    }

    public void setAtm(boolean atm) {
        this.atm = atm;
    }

    public void setOnlinePayment(boolean onlinePayment) {
        this.onlinePayment = onlinePayment;
    }
}
