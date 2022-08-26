package com.domain.pojo;

import java.io.Serializable;
import java.util.Date;

public class Device implements Serializable {
    private String licenseNumber;
    private String idName;
    private Date HtimeStart;
    private Date HtimeEnd;

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getIdName() {
        return idName;
    }

    public void setIdName(String idName) {
        this.idName = idName;
    }

    public Date getHtimeStart() {
        return HtimeStart;
    }

    public void setHtimeStart(Date htimeStart) {
        HtimeStart = htimeStart;
    }

    public Date getHtimeEnd() {
        return HtimeEnd;
    }

    public void setHtimeEnd(Date htimeEnd) {
        HtimeEnd = htimeEnd;
    }

    @Override
    public String toString() {
        return "Device{" +
                "licenseNumber='" + licenseNumber + '\'' +
                ", idName='" + idName + '\'' +
                ", HtimeStart=" + HtimeStart +
                ", HtimeEnd=" + HtimeEnd +
                '}';
    }
}
