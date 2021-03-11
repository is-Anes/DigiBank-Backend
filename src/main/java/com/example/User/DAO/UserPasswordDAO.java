package com.example.User.DAO;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;

public class UserPasswordDAO {

    private String oldPassword;

    private String newPassword;

    private String confirmNewPassword;

    public UserPasswordDAO() {
    }

    public UserPasswordDAO(String oldPassword, String newPassword, String confirmNewPassword) {
        this.oldPassword = oldPassword;
        this.newPassword = newPassword;
        this.confirmNewPassword = confirmNewPassword;
    }

    public String getOldPassword() {
        return oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public String getConfirmNewPassword() {
        return confirmNewPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public void setConfirmNewPassword(String confirmNewPassword) {
        this.confirmNewPassword = confirmNewPassword;
    }
}
