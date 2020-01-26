package com.lge.ivi.greencar.data;

public class ClimateDataDBType {
    public int _id;
    public int check;
    public int control;
    public String day;
    public int tempIdx;
    public int tempMd;
    public long time;

    public ClimateDataDBType() {
    }

    public ClimateDataDBType(int i, int i2, String str, int i3, long j, int i4, int i5) {
        this._id = i;
        this.check = i2;
        this.day = str;
        this.control = i3;
        this.time = j;
        this.tempMd = i4;
        this.tempIdx = i5;
    }

    public int getCheck() {
        return this.check;
    }

    public int getControl() {
        return this.control;
    }

    public String getDay() {
        return this.day;
    }

    public int getTempIdx() {
        return this.tempIdx;
    }

    public int getTempMd() {
        return this.tempMd;
    }

    public long getTime() {
        return this.time;
    }

    public int get_id() {
        return this._id;
    }

    public void setCheck(int i) {
        this.check = i;
    }

    public void setClimateDataDBType(int i, int i2, String str, float f, int i3, long j, int i4, int i5) {
        this._id = i;
        this.check = i2;
        this.day = str;
        this.control = i3;
        this.time = j;
        this.tempMd = i4;
        this.tempIdx = i5;
    }

    public void setControl(int i) {
        this.control = i;
    }

    public void setDay(String str) {
        this.day = str;
    }

    public void setTempIdx(int i) {
        this.tempIdx = i;
    }

    public void setTempMd(int i) {
        this.tempMd = i;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void set_id(int i) {
        this._id = i;
    }
}
