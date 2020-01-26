package com.lge.ivi.greencar.data;

public class ChargeElectronicItem {
    public int mLocation;
    public int mPortable;
    public int mStand;

    public ChargeElectronicItem() {
    }

    public ChargeElectronicItem(int i, int i2, int i3) {
        this.mStand = i;
        this.mPortable = i2;
        this.mLocation = i3;
    }

    public int getLocation() {
        return this.mLocation;
    }

    public int getPortable() {
        return this.mPortable;
    }

    public int getStand() {
        return this.mStand;
    }

    public void setLocation(int i) {
        this.mLocation = i;
    }

    public void setPortable(int i) {
        this.mPortable = i;
    }

    public void setStand(int i) {
        this.mStand = i;
    }
}
