package com.domain.pojo;

import java.io.Serializable;
import java.util.Date;

public class Status implements Serializable {
    private Date RtimeStart;
    private Date RtimeEnd;
    private Date HtimeStart;
    private Date HtimeEnd;
    private String RID;

    private Double price;
    private Boolean status;

    @Override
    public String toString() {
        return "Status{" +
                "RtimeStart=" + RtimeStart +
                ", RtimeEnd=" + RtimeEnd +
                ", HtimeStart=" + HtimeStart +
                ", HtimeEnd=" + HtimeEnd +
                ", price=" + price +
                ", status=" + status +
                '}';
    }

    public Date getRtimeStart() {
        return RtimeStart;
    }

    public void setRtimeStart(Date rtimeStart) {
        RtimeStart = rtimeStart;
    }

    public Date getRtimeEnd() {
        return RtimeEnd;
    }

    public void setRtimeEnd(Date rtimeEnd) {
        RtimeEnd = rtimeEnd;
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

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getRID() {
        return RID;
    }

    public void setRID(String RID) {
        this.RID = RID;
    }
}
