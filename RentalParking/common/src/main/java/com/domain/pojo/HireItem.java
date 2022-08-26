package com.domain.pojo;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

public class HireItem implements Serializable {
    private String HID;
    private String[] location;//省三级
    private String village;//小区
    private String region;//车位地址
    private Date[] time;//时间

    @Override
    public String toString() {
        return "HireItem{" +
                "HID='" + HID + '\'' +
                ", location=" + Arrays.toString(location) +
                ", village='" + village + '\'' +
                ", region='" + region + '\'' +
                ", time=" + Arrays.toString(time) +
                '}';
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public Date[] getTime() {
        return time;
    }

    public void setTime(Date[] time) {
        this.time = time;
    }

    public Date getTimeStart() { return time[0]; }

    public void setTimeStart(Date timeStart) {
        this.time[0]= timeStart;
    }

    public Date getTimeEnd() { return time[1]; }

    public void setTimeEnd(Date timeEnd) {
        this.time[1] = timeEnd;
    }

    public String getHID() {
        return HID;
    }

    public void setHID(String HID) {
        this.HID = HID;
    }
}
