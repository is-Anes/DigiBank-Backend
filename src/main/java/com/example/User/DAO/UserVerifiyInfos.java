package com.example.User.DAO;

import io.swagger.annotations.ApiModelProperty;

public class UserVerifiyInfos {

    @ApiModelProperty(notes="Phone Verification", name = "PhoneVerification", required = true)
    private boolean phoneVerified;

    @ApiModelProperty(notes="email Verification", name = "MailVerification", required = true)
    private boolean mailVerified;

    @ApiModelProperty(notes="Account Verification Verification", name = "AccountVerification")
    private boolean acountVerified;

    public UserVerifiyInfos(boolean phoneVerified, boolean mailVerified, boolean acountVerified) {
        this.phoneVerified = phoneVerified;
        this.mailVerified = mailVerified;
        this.acountVerified = acountVerified;
    }

    public boolean isPhoneVerified() {
        return phoneVerified;
    }

    public boolean isMailVerified() {
        return mailVerified;
    }

    public boolean isAcountVerified() {
        return acountVerified;
    }

    public void setPhoneVerified(boolean phoneVerified) {
        this.phoneVerified = phoneVerified;
    }

    public void setMailVerified(boolean mailVerified) {
        this.mailVerified = mailVerified;
    }

    public void setAcountVerified(boolean acountVerified) {
        this.acountVerified = acountVerified;
    }
}
