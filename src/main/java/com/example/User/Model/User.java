package com.example.User.Model;
import org.hibernate.validator.constraints.Email;
import org.hibernate.validator.constraints.Length;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;
import org.hibernate.validator.constraints.NotBlank;


import javax.persistence.CascadeType;
import javax.persistence.OneToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Size;

import java.util.Date;
import java.util.List;

@Document(collection = "Users")
public class User {
    @Id
    private String id;




    @NotNull(message = "firstName cannot be null")
    @NotBlank(message = "not blank")
    @Size(min = 3, max = 20, message = "firstName must be between 3 and 20 characters")
    private String firstName;


    @NotNull(message = "Lastname cannot be null")
    @Size(min = 3, max = 20, message = "lastName must be between 3 and 20 characters")
    private String lastName;

    @NotBlank
    @NotNull(message = "Country cannot be null")
    @Size(min = 3, max = 20, message = "Country must be between 3 and 20 characters")
    private String nationality;

    @NotNull(message = "PhoneNumber cannot be null")
    @Length(min = 3, max = 20,message ="La longeur doit etre min au 20 carcarteres")
    private String phoneNumber;


    @NotNull(message = "address cannot be null")
    @Size(min = 3, max = 20, message = "address must be between 3 and 50 characters")
    private String address;

    @NotNull(message = "role cannot be null")
    private List<String> roles;

    @Size(max = 50)
    @Email(message = "Email should be valid")
    private String email;

    @NotNull(message = "Password cannot be null")
    private String password;

    @DateTimeFormat(pattern="MM/dd/yyyy")
    @NotNull(message = "birthdate cannot be null and should be MM/dd/yyyy") @Past
    private Date birthDate;

    @NotNull(message = "CIN cannot be null")
    @Size(min = 8, max = 8, message = "CIN must be 8 characters")
    private String cin;

    @OneToOne(mappedBy = "User", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private Account account;







    private boolean phoneVerified;

    private boolean mailVerified;

    private boolean acountVerified;

    private String avatar;

    private String codePIN;





    //cons


    public User() {
    }

    // CONSTRUCTOR PARAM
    public User(String id, @NotBlank @NotNull(message = "firstName cannot be null") @Size(min = 3, max = 20, message = "firstName must be between 3 and 20 characters") String firstName,
                 @NotNull(message = "Lastname cannot be null") @Size(min = 3, max = 20, message = "lastName must be between 3 and 20 characters") String lastName,
                 @NotNull(message = "Country cannot be null") @Size(min = 3, max = 20, message = "Country must be between 3 and 20 characters") String nationality,
                 @NotNull(message = "PhoneNumber cannot be null") @Size(min = 8, max = 8, message = "phoneNumber must 8 numbers") String phoneNumber,
                 @NotNull(message = "address cannot be null") @Size(min = 3, max = 20, message = "address must be between 3 and 50 characters") String address,
                List<String> roles, @NotBlank @Size(max = 50) @Email(message = "Email should be valid") String email,
                 @NotNull(message = "Password cannot be null") String password,
                @NotNull(message = "Password cannot be null and should be MM/dd/yyyy") @Past Date birthDate,
                 @NotNull(message = "CIN cannot be null") @Size(min = 8, max = 8, message = "CIN must be 8 characters") String cin, Account account,
                boolean phoneVerified, boolean mailVerified, boolean acountVerified, String avatar, String codePIN) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.nationality = nationality;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.roles = roles;
        this.email = email;
        this.password = password;
        this.birthDate = birthDate;
        this.cin = cin;
        this.account = account;
        this.phoneVerified = phoneVerified;
        this.mailVerified = mailVerified;
        this.acountVerified = acountVerified;
        this.avatar = avatar;
        this.codePIN = codePIN;
    }


    //GETTERS
    public String getId() {
        return id;
    }


    @NotNull(message = "firstName cannot be null")
    @NotBlank(message = "not blank")
    @Size(min = 3, max = 20, message = "Size must be between 3 and 20 ")
    public String getFirstName() {
        return firstName;
    }


    @NotBlank(message = "not blank")
    @NotNull(message = "Lastname cannot be null")
    @Size(min = 3, max = 20, message = "lastName must be between 3 and 20 characters")
    public String getLastName() {
        return lastName;
    }



    @NotBlank
    @NotNull(message = "Country cannot be null")
    @Size(min = 3, max = 20, message = "Country must be between 3 and 20 characters")
    public String getNationality() {
        return nationality;
    }



    @NotNull(message = "PhoneNumber cannot be null")
    @Length(min = 3, max = 20,message ="La longeur doit etre min au 20 carcarteres")
    public String getPhoneNumber() {
        return phoneNumber;
    }


    @NotNull(message = "address cannot be null")
    @Size(min = 3, max = 20, message = "address must be between 3 and 50 characters")
    public String getAddress() {
        return address;
    }


    @NotNull(message = "role cannot be null")
    public List<String> getRoles(){ return  roles; }

    @NotNull(message = "Email cannot be null")
    @Size(min = 3, max = 20, message = "email must be between 3 and 50 characters")
    public String getEmail() {
        return email;
    }

    @NotNull(message = "Password cannot be null")
    public String getPassword() {
        return password;
    }


    public Date getBirthDate() {
        return birthDate;
    }

    public String getCin() {
        return cin;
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

    public String getAvatar() {
        return avatar;
    }

    public String getCodePIN() {
        return codePIN;
    }

    public Account getAccount() {
        return account;
    }







    //SETTERS


    public void setId(String id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setRoles(List<String> roles) { this.roles = roles; }


    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public void setCin(String cin) {
        this.cin = cin;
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

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public void setCodePIN(String codePIN) {
        this.codePIN = codePIN;
    }

    public void setAccount(Account account) {
        this.account = account;
    }



}

