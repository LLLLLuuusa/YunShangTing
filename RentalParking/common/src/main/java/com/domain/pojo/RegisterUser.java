package com.domain.pojo;

import java.io.Serializable;

public class RegisterUser implements Serializable {
    private int UID;
    private String licenseNumber;
    private String Password;
    private String Email;
    private String code;

    @Override
    public String toString() {
        return "RegisterUser{" +
                "UID=" + UID +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", Password='" + Password + '\'' +
                ", Email='" + Email + '\'' +
                ", code='" + code + '\'' +
                '}';
    }

    public int getUID() {
        return UID;
    }

    public void setUID(int UID) {
        this.UID = UID;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public User getUser(){
        return new User(licenseNumber,Password,Email);
    }
}
