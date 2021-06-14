package com.example.User.DAO;

import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Email;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.NotBlank;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.File;
import java.util.Date;

public class KYCPhotos {
    @ApiModelProperty(notes="first name of the user", name = "first name", required = true)
    @NotNull(message = "firstName cannot be null")
    @Size(min = 3, max = 20, message = "firstName must be between 3 and 20 characters")
    private String firstName;

    @ApiModelProperty(notes="last name of the user", name = "last name", required = true)
    @NotNull(message = "Lastname cannot be null")
    @Size(min = 3, max = 20, message = "lastName must be between 3 and 20 characters")
    private String lastName;

    @ApiModelProperty(notes="nationality of the user", name = "nationality", required = true)
    @NotBlank
    @NotNull(message = "Country cannot be null")
    @Size(min = 3, max = 20, message = "Country must be between 3 and 20 characters")
    private String nationality;

    @ApiModelProperty(notes="Phone number of the user", name = "Phone number", required = true)
    @NotNull(message = "PhoneNumber cannot be null")
    @Length(min = 8, max = 8,message ="Phone Number must be 8 numbers")
    private String phoneNumber;

    @ApiModelProperty(notes="Address of the user", name = "Address", required = true)
    @NotNull(message = "address cannot be null")
    @Size(min = 3, max = 20, message = "address must be between 3 and 50 characters")
    private String address;

    @ApiModelProperty(notes="Role of the user", name = "Role", required = true)
    @NotNull(message = "role cannot be null")
    private String roles;

    @ApiModelProperty(notes="Email of the user", name = "Email", required = true)
    @Size(max = 50)
    @Email(message = "Email should be valid")
    private String email;

    @ApiModelProperty(notes="Birth date of the user", name = "BirthDate", required = true)
    private Date birthDate;

    @ApiModelProperty(notes="CIN number of the user", name = "CIN", required = true)
    @NotNull(message = "CIN cannot be null")
    @Size(min = 8, max = 8, message = "CIN must be 8 characters")
    private String cin;


    @ApiModelProperty(notes="Phone Verification", name = "PhoneVerification", required = true)
    private boolean phoneVerified;

    @ApiModelProperty(notes="email Verification", name = "MailVerification", required = true)
    private boolean mailVerified;

    @ApiModelProperty(notes="Account Verification Verification", name = "AccountVerification")
    private boolean acountVerified;

    @ApiModelProperty(notes="PIN CODE", name = "PIN", required = true)
    private String codePIN;

    private  Date createdAt;

    private MultipartFile[] files;

    public KYCPhotos() {
    }

    public KYCPhotos(@NotNull(message = "firstName cannot be null") @Size(min = 3, max = 20, message = "firstName must be between 3 and 20 characters") String firstName, @NotNull(message = "Lastname cannot be null") @Size(min = 3, max = 20, message = "lastName must be between 3 and 20 characters") String lastName, @NotNull(message = "Country cannot be null") @Size(min = 3, max = 20, message = "Country must be between 3 and 20 characters") String nationality, @NotNull(message = "PhoneNumber cannot be null") String phoneNumber, @NotNull(message = "address cannot be null") @Size(min = 3, max = 20, message = "address must be between 3 and 50 characters") String address, @NotNull(message = "role cannot be null") String roles, @Size(max = 50) String email, Date birthDate, @NotNull(message = "CIN cannot be null") @Size(min = 8, max = 8, message = "CIN must be 8 characters") String cin, boolean phoneVerified, boolean mailVerified, boolean acountVerified, String codePIN, Date createdAt, MultipartFile[] files) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.nationality = nationality;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.roles = roles;
        this.email = email;
        this.birthDate = birthDate;
        this.cin = cin;
        this.phoneVerified = phoneVerified;
        this.mailVerified = mailVerified;
        this.acountVerified = acountVerified;
        this.codePIN = codePIN;
        this.createdAt = createdAt;
        this.files = files;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public boolean isPhoneVerified() {
        return phoneVerified;
    }

    public void setPhoneVerified(boolean phoneVerified) {
        this.phoneVerified = phoneVerified;
    }

    public boolean isMailVerified() {
        return mailVerified;
    }

    public void setMailVerified(boolean mailVerified) {
        this.mailVerified = mailVerified;
    }

    public boolean isAcountVerified() {
        return acountVerified;
    }

    public void setAcountVerified(boolean acountVerified) {
        this.acountVerified = acountVerified;
    }

    public String getCodePIN() {
        return codePIN;
    }

    public void setCodePIN(String codePIN) {
        this.codePIN = codePIN;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public MultipartFile[] getFiles() {
        return files;
    }

    public void setFiles(MultipartFile[] files) {
        this.files = files;
    }
}
