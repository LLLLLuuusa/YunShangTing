package com.domain.pojo;

import java.io.Serializable;

public class Pay implements Serializable {
    private String licenseNumber;
    private boolean isPay;

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public boolean isPay() {
        return isPay;
    }

    public void setPay(boolean pay) {
        isPay = pay;
    }

    @Override
    public String toString() {
        return "Pay{" +
                "licenseNumber='" + licenseNumber + '\'' +
                ", isPay=" + isPay +
                '}';
    }
}
