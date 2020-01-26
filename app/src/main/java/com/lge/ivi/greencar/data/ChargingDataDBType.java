package com.lge.ivi.greencar.data;

public class ChargingDataDBType {
    public int _id;
    public int check;
    public String day;
    public long endTime;
    public int mode;
    public String rate;
    public long startTime;

    public ChargingDataDBType() {
    }

    public ChargingDataDBType(int i, int i2, int i3, long j, long j2, String str, String str2) {
        this._id = i;
        this.check = i2;
        this.mode = i3;
        this.startTime = j;
        this.endTime = j2;
        this.day = str;
        this.rate = str2;
    }

    public ChargingDataDBType(int i, int i2, int i3, long j, String str, String str2) {
        this._id = i;
        this.check = i2;
        this.mode = i3;
        this.startTime = j;
        this.endTime = -1;
        this.day = str;
        this.rate = str2;
    }

    public int getCheck() {
        return this.check;
    }

    public String getDay() {
        return this.day;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public int getMode() {
        return this.mode;
    }

    public String getRate() {
        return this.rate;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int get_id() {
        return this._id;
    }

    public void setChargingDataDBType(int i, int i2, long j, long j2, String str, String str2) {
        this._id = i;
        this.check = i2;
        this.startTime = j;
        this.endTime = j2;
        this.day = str;
        this.rate = str2;
        this.mode = 3;
    }

    public void setChargingDataDBType(int i, int i2, long j, long j2, String str, String str2, int i3) {
        this._id = i;
        this.check = i2;
        this.startTime = j;
        this.endTime = j2;
        this.day = str;
        this.rate = str2;
        this.mode = i3;
    }

    public void setChargingDataDBType(int i, int i2, long j, String str, String str2) {
        this._id = i;
        this.check = i2;
        this.startTime = j;
        this.endTime = -1;
        this.day = str;
        this.rate = str2;
        this.mode = 2;
    }

    public void setCheck(int i) {
        this.check = i;
    }

    public void setDay(String str) {
        this.day = str;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public void setMode(int i) {
        this.mode = i;
    }

    public void setRate(String str) {
        this.rate = str;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public void set_id(int i) {
        this._id = i;
    }
}
