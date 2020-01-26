package com.lge.ivi.greencar.data;

import android.content.Context;
import android.util.Log;

public class DepartureClimateItem {
    public int[] mDayRepeat;
    public int mDefrostCtr;
    public int mDepartHour;
    public int mDepartMin;
    public int mEnable;
    public int mPreCondSet;
    public int mTempIdx;
    public int mTempUnit;

    public DepartureClimateItem() {
    }

    public DepartureClimateItem(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6, int i7) {
        this.mDepartHour = i;
        this.mDepartMin = i2;
        this.mDayRepeat = iArr;
        this.mTempIdx = i3;
        this.mTempUnit = i4;
        this.mDefrostCtr = i5;
        this.mPreCondSet = i6;
        this.mEnable = i7;
    }

    /* renamed from: a */
    private void m2136a(DepartureClimateItem departureClimateItem, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        if (!z) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DepartureClimateItem-isSameValue() -  departHour is not equal\nTMU departHour : " + this.mDepartHour + "\nHCU departHour : " + departureClimateItem.mDepartHour);
        }
        if (!z2) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DepartureClimateItem-isSameValue() -  departMin is not equal\nTMU departMin : " + this.mDepartMin + "\nHCU departMin : " + departureClimateItem.mDepartMin);
        }
        if (!z3) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DepartureClimateItem-isSameValue() -  tempIdx is not equal\nTMU tempIdx : " + this.mTempIdx + "\nHCU tempIdx : " + departureClimateItem.mTempIdx);
        }
        if (!z4) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DepartureClimateItem-isSameValue() -  tempUnit is not equal\nTMU tempUnit : " + this.mTempUnit + "\nHCU tempUnit : " + departureClimateItem.mTempUnit);
        }
        if (!z5) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DepartureClimateItem-isSameValue() -  defrost is not equal\nTMU defrost : " + this.mDefrostCtr + "\nHCU defrost : " + departureClimateItem.mDefrostCtr);
        }
        if (!z6) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DepartureClimateItem-isSameValue() -  temperatureSet is not equal\nTMU temperatureSet : " + this.mPreCondSet + "\nHCU temperatureSet : " + departureClimateItem.mPreCondSet);
        }
        if (!z7) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- DepartureClimateItem-isSameValue() -  departSet is not equal\nTMU departSet : " + this.mEnable + "\nHCU departSet : " + departureClimateItem.mEnable);
        }
    }

    /* renamed from: a */
    private boolean m2137a(Context context, DepartureClimateItem departureClimateItem, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        for (int i = 0; i < 7; i++) {
            if (this.mDayRepeat[i] != departureClimateItem.mDayRepeat[i]) {
                Log.e("GreenCar", "GreenCar-- ===============================================");
                Log.e("GreenCar", "GreenCar-- DepartureClimateItem-checkSame() - mCharDay is not equal");
                return false;
            }
        }
        if (!z || !z2 || !z3 || !z4 || !z5 || !z6 || !z7) {
            return this.mPreCondSet == departureClimateItem.mPreCondSet && this.mPreCondSet == 0 && z && z2 && z5 && z7;
        }
        return true;
    }

    public int getClimateSet() {
        return this.mPreCondSet;
    }

    public int[] getDayRepeat() {
        return this.mDayRepeat;
    }

    public int getDefrostCtr() {
        return this.mDefrostCtr;
    }

    public int getDepartHour() {
        return this.mDepartHour;
    }

    public int getDepartMin() {
        return this.mDepartMin;
    }

    public int getEnableSet() {
        return this.mEnable;
    }

    public int getPreCondSet() {
        return this.mPreCondSet;
    }

    public int getTempIdx() {
        return this.mTempIdx;
    }

    public int getTempUnit() {
        return this.mTempUnit;
    }

    public boolean isSameValue(Context context, DepartureClimateItem departureClimateItem, int i) {
        boolean z = this.mEnable == departureClimateItem.mEnable;
        boolean z2 = this.mDepartHour == departureClimateItem.mDepartHour;
        boolean z3 = this.mDepartMin == departureClimateItem.mDepartMin;
        boolean z4 = true;
        boolean z5 = true;
        boolean z6 = true;
        boolean z7 = true;
        if (i == 32) {
            z7 = this.mPreCondSet == departureClimateItem.mPreCondSet;
            z6 = this.mDefrostCtr == departureClimateItem.mDefrostCtr;
            z5 = this.mTempUnit == departureClimateItem.mTempUnit;
            z4 = this.mTempIdx == departureClimateItem.mTempIdx;
        }
        m2136a(departureClimateItem, z2, z3, z4, z5, z6, z7, z);
        return m2137a(context, departureClimateItem, z2, z3, z4, z5, z6, z7, z);
    }

    public boolean isSameValueDeEv(Context context, DepartureClimateItem departureClimateItem, int i, boolean z) {
        boolean z2 = this.mEnable == departureClimateItem.mEnable;
        boolean z3 = this.mDepartHour == departureClimateItem.mDepartHour;
        boolean z4 = this.mDepartMin == departureClimateItem.mDepartMin;
        boolean z5 = true;
        boolean z6 = true;
        boolean z7 = true;
        boolean z8 = true;
        if (z) {
            z8 = this.mPreCondSet == departureClimateItem.mPreCondSet;
            z7 = this.mDefrostCtr == departureClimateItem.mDefrostCtr;
            z6 = this.mTempUnit == departureClimateItem.mTempUnit;
            z5 = this.mTempIdx == departureClimateItem.mTempIdx;
        }
        m2136a(departureClimateItem, z3, z4, z5, z6, z7, z8, z2);
        return m2137a(context, departureClimateItem, z3, z4, z5, z6, z7, z8, z2);
    }

    public void setClimateSet(int i) {
        this.mPreCondSet = i;
    }

    public void setDayRepeat(int[] iArr) {
        this.mDayRepeat = iArr;
    }

    public void setDefrostCtr(int i) {
        this.mDefrostCtr = i;
    }

    public void setDepartHour(int i) {
        this.mDepartHour = i;
    }

    public void setDepartMin(int i) {
        this.mDepartMin = i;
    }

    public void setDepartureClimateItem(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6, int i7) {
        this.mDepartHour = i;
        this.mDepartMin = i2;
        this.mDayRepeat = iArr;
        this.mTempIdx = i3;
        this.mTempUnit = i4;
        this.mDefrostCtr = i5;
        this.mPreCondSet = i6;
        this.mEnable = i7;
    }

    public void setEnableSet(int i) {
        this.mEnable = i;
    }

    public void setPreCondSet(int i) {
        this.mPreCondSet = i;
    }

    public void setTempIdx(int i) {
        this.mTempIdx = i;
    }

    public void setTempUnit(int i) {
        this.mTempUnit = i;
    }
}
