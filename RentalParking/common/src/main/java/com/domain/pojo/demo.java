package com.domain.pojo;

import java.io.Serializable;
import java.util.Arrays;

public class demo implements Serializable {
    String village;
    String[] location;

    @Override
    public String toString() {
        return "demo{" +
                "village='" + village + '\'' +
                ", location=" + Arrays.toString(location) +
                '}';
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String[] getLocation() {
        return location;
    }

    public void setLocation(String[] location) {
        this.location = location;
    }
}
