package com.lge.ivi.greencar.utils;

public class HistoryInfo {
    public int _id;
    public float averageFuel;
    public long date;
    public int endDistance;
    public int fuelType;
    public int level;
    public int startDistance;
    public int unit;

    public HistoryInfo() {
    }

    public HistoryInfo(int i, long j, int i2, int i3, int i4, float f, int i5, int i6) {
        this._id = i;
        this.date = j;
        this.startDistance = i2;
        this.endDistance = i3;
        this.unit = i4;
        this.averageFuel = f;
        this.level = i5;
        this.fuelType = i6;
    }
}
