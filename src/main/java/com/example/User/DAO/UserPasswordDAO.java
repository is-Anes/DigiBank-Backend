package com.example.User.DAO;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class UserPasswordDAO {

    @Size(min = 4, max = 4, message = "Passcode must be 4 Digits")
    private String oldCodePIN;

    @Size(min = 4, max = 4, message = "Passcode must be 4 Digits")
    private String newCodePIN;

    @Size(min = 4, max = 4, message = "Passcode must be 4 Digits")
    private String confirmNewCodePIN;

    public UserPasswordDAO() {
    }

    public UserPasswordDAO(@Size(min = 4, max = 4, message = "Passcode must be 4 Digits") String oldCodePIN,@Size(min = 4, max = 4, message = "Passcode must be 4 Digits") String newCodePIN,@Size(min = 4, max = 4, message = "Passcode must be 4 Digits") String confirmNewCodePIN) {
        this.oldCodePIN = oldCodePIN;
        this.newCodePIN = newCodePIN;
        this.confirmNewCodePIN = confirmNewCodePIN;
    }

    public String getOldCodePIN() {
        return oldCodePIN;
    }

    public String getNewCodePIN() {
        return newCodePIN;
    }

    public String getConfirmNewCodePIN() {
        return confirmNewCodePIN;
    }

    public void setOldCodePIN(String oldCodePIN) {
        this.oldCodePIN = oldCodePIN;
    }

    public void setNewCodePIN(String newCodePIN) {
        this.newCodePIN = newCodePIN;
    }

    public void setConfirmNewCodePIN(String confirmNewCodePIN) {
        this.confirmNewCodePIN = confirmNewCodePIN;
    }
}
