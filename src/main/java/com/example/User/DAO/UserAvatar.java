package com.example.User.DAO;

import io.swagger.annotations.ApiModelProperty;
import org.bson.types.Binary;

public class UserAvatar {
    @ApiModelProperty(notes="User's Avatar", name = "Avatar")
    private Binary avatar;

    public UserAvatar() {
    }

    public UserAvatar(Binary avatar) {
        this.avatar = avatar;
    }

    public Binary getAvatar() {
        return avatar;
    }

    public void setAvatar(Binary avatar) {
        this.avatar = avatar;
    }
}
