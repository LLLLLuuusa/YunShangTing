package com.domain.pojo;

import java.io.Serializable;

/**
 * 用户类
 */
public class User implements Serializable {
    private String UID;
    private String licenseNumber;
    private String Password;
    private String Email;

    public User() {
    }

    public User(String licenseNumber, String password) {
        this.licenseNumber = licenseNumber;
        Password = password;
    }

    public User(String licenseNumber, String password, String email) {
        this.licenseNumber = licenseNumber;
        Password = password;
        Email = email;
    }

    public String getUID() {
        return UID;
    }

    public void setUID(String UID) {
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



    @Override
    public String toString() {
        return "User{" +
                "UID=" + UID +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", Password='" + Password + '\'' +
                ", Email='" + Email + '\'' +
                '}';
    }
}
