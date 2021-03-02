package com.example.User.Model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;
import javax.validation.constraints.*;
import java.util.Date;
import java.util.List;

@Document(collection = "Users")
public class User {
    @Id
    private String id;


    @NotBlank
    @NotNull(message = "firstName cannot be null")
    @Size(min = 3, max = 20, message = "firstName must be between 3 and 20 characters")
    private String firstName;


    @NotBlank
    @NotNull(message = "Lastname cannot be null")
    @Size(min = 3, max = 20, message = "lastName must be between 3 and 20 characters")
    private String lastName;

    @NotBlank
    @NotNull(message = "Country cannot be null")
    @Size(min = 3, max = 20, message = "Country must be between 3 and 20 characters")
    private String country;

    @NotBlank
    @NotNull(message = "PhoneNumber cannot be null")
    @Size(min = 8, max = 8, message = "phoneNumber must 8 numbers")
    private String phoneNumber;


    @NotBlank
    @NotNull(message = "address cannot be null")
    @Size(min = 3, max = 20, message = "address must be between 3 and 50 characters")
    private String address;


    @NotBlank
    @NotNull(message = "role cannot be null")
    private List<String> roles;


    @NotBlank
    @Size(max = 50)
    @Email(message = "Email should be valid")
    private String email;


    @NotBlank
    @NotNull(message = "Password cannot be null")
    private String password;


    @DateTimeFormat(pattern="MM/dd/yyyy")
    @NotNull(message = "birthdate cannot be null and should be MM/dd/yyyy") @Past
    private Date birthDate;


    @NotBlank
    @NotNull(message = "CIN cannot be null")
    @Size(min = 8, max = 8, message = "CIN must be 8 characters")
    private String cin;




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
                @NotBlank @NotNull(message = "Lastname cannot be null") @Size(min = 3, max = 20, message = "lastName must be between 3 and 20 characters") String lastName,
                @NotBlank @NotNull(message = "Country cannot be null") @Size(min = 3, max = 20, message = "Country must be between 3 and 20 characters") String country,
                @NotBlank @NotNull(message = "PhoneNumber cannot be null") @Size(min = 8, max = 8, message = "phoneNumber must 8 numbers") String phoneNumber,
                @NotBlank @NotNull(message = "address cannot be null") @Size(min = 3, max = 20, message = "address must be between 3 and 50 characters") String address,
                List<String> roles, @NotBlank @Size(max = 50) @Email(message = "Email should be valid") String email,
                @NotBlank @NotNull(message = "Password cannot be null") String password,
                @NotNull(message = "Password cannot be null and should be MM/dd/yyyy") @Past Date birthDate,
                @NotBlank @NotNull(message = "CIN cannot be null") @Size(min = 8, max = 8, message = "CIN must be 8 characters") String cin,
                boolean phoneVerified, boolean mailVerified, boolean acountVerified, String avatar, String codePIN) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.country = country;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.roles = roles;
        this.email = email;
        this.password = password;
        this.birthDate = birthDate;
        this.cin = cin;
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

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getCountry() {
        return country;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public List<String> getRoles(){ return  roles; }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Date getBirthdate() {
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

    public void setCountry(String country) {
        country = country;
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

    public void setBirthdate(Date birthDate) {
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

}
