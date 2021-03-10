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

    @ApiModelProperty(notes="address", name = "BranchAddress", required = true)
    private String address;

    @ApiModelProperty(notes="Branch Opening Time", name = "Branch Opening time", required = true)
    private Date openAt;

    @ApiModelProperty(notes="Branch closing Time", name = "Branch closing time", required = true)
    private Date closeAt;

    @ApiModelProperty(notes="Bank that branch belongs to ", name = "Bank", required = true)
    private String bankId;


    public Branch() {
    }

    public Branch(String id, String address, Date openAt, Date closeAt, String bankId) {
        this.id = id;
        this.address = address;
        this.openAt = openAt;
        this.closeAt = closeAt;
        this.bankId = bankId;
    }

    public String getId() {
        return id;
    }

    public String getBankId() {
        return bankId;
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

    public void setAddress(String address) {
        this.address = address;
    }

    public void setOpenAt(Date openAt) {
        this.openAt = openAt;
    }

    public void setCloseAt(Date closeAt) {
        this.closeAt = closeAt;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }
}
