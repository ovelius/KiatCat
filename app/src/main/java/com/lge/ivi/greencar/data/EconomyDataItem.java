package com.lge.ivi.greencar.data;

import android.content.Context;
import android.util.Log;

public class EconomyDataItem {
    public int mChgCtrMod;
    public int mEHourWeekday;
    public int mEHourWeekend;
    public int mEMinWeekday;
    public int mEMinWeekend;
    public int mSHourWeekday;
    public int mSHourWeekend;
    public int mSMinWeekday;
    public int mSMinWeekend;

    public EconomyDataItem() {
    }

    public EconomyDataItem(int i, int i2, int i3, int i4, int i5) {
        this.mSHourWeekday = i;
        this.mSMinWeekday = i2;
        this.mEHourWeekday = i3;
        this.mEMinWeekday = i4;
        this.mSHourWeekend = 31;
        this.mSMinWeekend = 70;
        this.mEHourWeekend = 31;
        this.mEMinWeekend = 70;
        this.mChgCtrMod = i5;
    }

    public EconomyDataItem(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.mSHourWeekday = i;
        this.mSMinWeekday = i2;
        this.mEHourWeekday = i3;
        this.mEMinWeekday = i4;
        this.mSHourWeekend = i5;
        this.mSMinWeekend = i6;
        this.mEHourWeekend = i7;
        this.mEMinWeekend = i8;
        this.mChgCtrMod = i9;
    }

    public int getChgCtrMod() {
        return this.mChgCtrMod;
    }

    public int geteHourWeekday() {
        return this.mEHourWeekday;
    }

    public int geteHourWeekend() {
        return this.mEHourWeekend;
    }

    public int geteMinWeekday() {
        return this.mEMinWeekday;
    }

    public int geteMinWeekend() {
        return this.mEMinWeekend;
    }

    public int getsHourWeekday() {
        return this.mSHourWeekday;
    }

    public int getsHourWeekend() {
        return this.mSHourWeekend;
    }

    public int getsMinWeekday() {
        return this.mSMinWeekday;
    }

    public int getsMinWeekend() {
        return this.mSMinWeekend;
    }

    public boolean isSameValue(Context context, EconomyDataItem economyDataItem) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        boolean z6 = this.mSHourWeekday == economyDataItem.mSHourWeekday;
        boolean z7 = this.mSMinWeekday == economyDataItem.mSMinWeekday;
        boolean z8 = this.mEHourWeekday == economyDataItem.mEHourWeekday;
        boolean z9 = this.mEMinWeekday == economyDataItem.mEMinWeekday;
        if (true /*((MainApplication) context.getApplicationContext()).getCarType() == 33 */) {
            z = true;
            z2 = true;
            z3 = true;
            z4 = true;
        } else {
            z = this.mEMinWeekend == economyDataItem.mEMinWeekend;
            z2 = this.mEHourWeekend == economyDataItem.mEHourWeekend;
            z3 = this.mSMinWeekend == economyDataItem.mSMinWeekend;
            z4 = this.mSHourWeekend == economyDataItem.mSHourWeekend;
        }
        if (this.mChgCtrMod == economyDataItem.mChgCtrMod) {
            z5 = true;
        }
        printLog(economyDataItem, z6, z7, z8, z9, z4, z3, z2, z, z5);
        return sameCheck(z6, z7, z8, z9, z4, z3, z2, z, z5);
    }

    public void printLog(EconomyDataItem economyDataItem, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        if (!z) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- EconomyDataItem-isSameValue() -  mSHourWeekday is not equal\nTMU mSHourWeekday : " + this.mSHourWeekday + "\nHCU mSHourWeekday : " + economyDataItem.mSHourWeekday);
        }
        if (!z2) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- EconomyDataItem-isSameValue() -  mSMinWeekday is not equal\nTMU mSMinWeekday : " + this.mSMinWeekday + "\nHCU mSMinWeekday : " + economyDataItem.mSMinWeekday);
        }
        if (!z3) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- EconomyDataItem-isSameValue() -  mEHourWeekday is not equal\nTMU mEHourWeekday : " + this.mEHourWeekday + "\nHCU mEHourWeekday : " + economyDataItem.mEHourWeekday);
        }
        if (!z4) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- EconomyDataItem-isSameValue() -  mEMinWeekday is not equal\nTMU mEMinWeekday : " + this.mEMinWeekday + "\nHCU mEMinWeekday : " + economyDataItem.mEMinWeekday);
        }
        printLog2(economyDataItem, z5, z6, z7, z8, z9);
    }

    public void printLog2(EconomyDataItem economyDataItem, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (!z) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- EconomyDataItem-isSameValue() -  mSHourWeekend is not equal\nTMU mSHourWeekend : " + this.mSHourWeekend + "\nHCU mSHourWeekend : " + economyDataItem.mSHourWeekend);
        }
        if (!z2) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- EconomyDataItem-isSameValue() -  mSMinWeekend is not equal\nTMU mSMinWeekend : " + this.mSMinWeekend + "\nHCU mSMinWeekend : " + economyDataItem.mSMinWeekend);
        }
        if (!z3) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- EconomyDataItem-isSameValue() -  mEHourWeekend is not equal\nTMU mEHourWeekend : " + this.mEHourWeekend + "\nHCU mEHourWeekend : " + economyDataItem.mEHourWeekend);
        }
        if (!z4) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- EconomyDataItem-isSameValue() -  mEMinWeekend is not equal\nTMU mEMinWeekend : " + this.mEMinWeekend + "\nHCU mEMinWeekend : " + economyDataItem.mEMinWeekend);
        }
        if (!z5) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- EconomyDataItem-isSameValue() -  chgCtrMod is not equal\nTMU chgCtrMod : " + this.mChgCtrMod + "\nHCU chgCtrMod : " + economyDataItem.mChgCtrMod);
        }
    }

    public boolean sameCheck(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        return z && z2 && z3 && z4 && z5 && z6 && z7 && z8 && z9;
    }

    public void setChgCtrMod(int i) {
        this.mChgCtrMod = i;
    }

    public void setDeEvEconomyDataItem(int i, int i2, int i3, int i4, int i5) {
        this.mSHourWeekday = i;
        this.mSMinWeekday = i2;
        this.mEHourWeekday = i3;
        this.mEMinWeekday = i4;
        this.mSHourWeekend = i;
        this.mSMinWeekend = i2;
        this.mEHourWeekend = i3;
        this.mEMinWeekend = i4;
        this.mChgCtrMod = i5;
    }

    public void setEconomyDataItem(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.mSHourWeekday = i;
        this.mSMinWeekday = i2;
        this.mEHourWeekday = i3;
        this.mEMinWeekday = i4;
        this.mSHourWeekend = i5;
        this.mSMinWeekend = i6;
        this.mEHourWeekend = i7;
        this.mEMinWeekend = i8;
        this.mChgCtrMod = i9;
    }

    public void seteHourWeekday(int i) {
        this.mEHourWeekday = i;
    }

    public void seteHourWeekend(int i) {
        this.mEHourWeekend = i;
    }

    public void seteMinWeekday(int i) {
        this.mEMinWeekday = i;
    }

    public void seteMinWeekend(int i) {
        this.mEMinWeekend = i;
    }

    public void setsHourWeekday(int i) {
        this.mSHourWeekday = i;
    }

    public void setsHourWeekend(int i) {
        this.mSHourWeekend = i;
    }

    public void setsMinWeekday(int i) {
        this.mSMinWeekday = i;
    }

    public void setsMinWeekend(int i) {
        this.mSMinWeekend = i;
    }
}
