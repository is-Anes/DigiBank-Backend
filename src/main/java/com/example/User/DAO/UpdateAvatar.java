package com.example.User.DAO;

import io.swagger.annotations.ApiModelProperty;
import java.io.File;

public class UpdateAvatar {

    @ApiModelProperty(notes="User's Avatar", name = "Avatar")
    private File avatar;

    public UpdateAvatar() {
    }

    public UpdateAvatar(File avatar) {
        this.avatar = avatar;
    }

    public File getAvatar() {
        return avatar;
    }

    public void setAvatar(File avatar) {
        this.avatar = avatar;
    }
}
