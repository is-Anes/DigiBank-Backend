package com.example.User.DAO;

public class UpdateFreez {
    private  int index;

    private  boolean status;

    private String type;

    public UpdateFreez() {
    }

    public UpdateFreez(int index, boolean status, String type) {
        this.index = index;
        this.status = status;
        this.type = type;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
