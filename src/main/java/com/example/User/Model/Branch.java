package com.example.User.Model;

import io.swagger.annotations.ApiModelProperty;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "branch")
public class Branch {

    @Id
    private String id;

    private ObjectId Bank;

    @ApiModelProperty(notes="address", name = "BranchAddress", required = true)
    private String address;

    @ApiModelProperty(notes="Branch Opening Time", name = "Branch Opening time", required = true)
    private Date openAt;

    @ApiModelProperty(notes="Branch closing Time", name = "Branch closing time", required = true)
    private Date closeAt;


    public Branch() {
    }

    public Branch(String id,ObjectId Bank, String address, Date openAt, Date closeAt) {
        this.id = id;
        this.Bank = Bank;
        this.address = address;
        this.openAt = openAt;
        this.closeAt = closeAt;
    }


    public String getId() {
        return id;
    }

    public ObjectId getBank() {
        return Bank;
    }

    public String getAddress() {
        return address;
    }

    public Date getOpenAt() {
        return openAt;
    }

    public Date getCloseAt() {
        return closeAt;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setBank(ObjectId bank) {
        Bank = bank;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setOpenAt(Date openAt) {
        this.openAt = openAt;
    }

    public void setCloseAt(Date closeAt) {
        this.closeAt = closeAt;
    }
}
