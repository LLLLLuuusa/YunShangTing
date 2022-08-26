package com.domain.pojo;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class RentalItem implements Serializable {
    private String RID;
    private String idName;//设备ID
    private String region;//车位地址
    private String[] location;//省三级
    private String village;//小区
    private Date[] time;//时间
    private Date timeStart;
    private Date timeEnd;
    private double price;//价格

    @Override
    public String toString() {
        return "RentalItem{" +
                "RID=" + RID +
                ", idName='" + idName + '\'' +
                ", region='" + region + '\'' +
                ", location=" + Arrays.toString(location) +
                ", village='" + village + '\'' +
                ", time=" + Arrays.toString(time) +
                ", price=" + price +
                '}';
    }

    public String getRID() {
        return RID;
    }

    public void setRID(String RID) {
        this.RID = RID;
    }

    public String getIdName() {
        return idName;
    }

    public void setIdName(String idName) {
        this.idName = idName;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getLocation() {
        return Arrays.toString(location);
    }

    public void setLocation(String[] location) {
        this.location = location;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public Date[] getTime() {
        return time;
    }

    public void setTime(Date[] time) {
        this.time = time;
    }

    public Date getTimeStart() {
        return time[0];
    }

    public void setTimeStart(Date timeStart) {
        this.time[0]= timeStart;
    }

    public Date getTimeEnd() {
        return time[1];
    }

    public void setTimeEnd(Date timeEnd) {
        this.time[1] = timeEnd;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
