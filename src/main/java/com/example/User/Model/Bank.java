package com.example.User.Model;

import io.swagger.annotations.ApiModelProperty;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Document(collection = "Bank")
public class Bank {
    @Id
    private String id;

    @ApiModelProperty(notes="CommercialName", name = "CommercialName", required = true)
    private String CommercialName;


    public Bank() {
    }

    public Bank(String id, String commercialName, ObjectId branch) {
        this.id = id;
        CommercialName = commercialName;
    }

    public String getId() {
        return id;
    }

    public String getCommercialName() {
        return CommercialName;
    }


    public void setId(String id) {
        this.id = id;
    }

    public void setCommercialName(String commercialName) {
        CommercialName = commercialName;
    }

}
