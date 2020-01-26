package com.lge.ivi.greencar.data;

public class ChargeLimitItem {
    public int mFastLimit;
    public int mLocationLimit;
    public int mNormalLimit;

    public ChargeLimitItem() {
    }

    public ChargeLimitItem(int i, int i2, int i3) {
        this.mFastLimit = i;
        this.mNormalLimit = i2;
        this.mLocationLimit = i3;
    }

    public int getFast() {
        return this.mFastLimit;
    }

    public int getLocation() {
        return this.mLocationLimit;
    }

    public int getNormal() {
        return this.mNormalLimit;
    }

    public void setFast(int i) {
        this.mFastLimit = i;
    }

    public void setLocation(int i) {
        this.mLocationLimit = i;
    }

    public void setNormal(int i) {
        this.mNormalLimit = i;
    }
}
