package com.lge.ivi.greencar.data;

import android.util.Log;

public class ClimateDataHcuType {
    public int[] mConDay;
    public int mConDefog;
    public int mConHour;
    public int mConMin;
    public int mConSet;
    public int mConTempIdx;
    public int mConTempMD;

    public ClimateDataHcuType() {
        this.mConDay = new int[]{0, 0, 0, 0, 0, 0, 0};
    }

    public ClimateDataHcuType(int i, int i2, int i3, int[] iArr, int i4, int i5, int i6) {
        this.mConSet = i;
        this.mConMin = i2;
        this.mConHour = i3;
        this.mConDay = iArr;
        this.mConTempMD = i4;
        this.mConDefog = i5;
        this.mConTempIdx = i6;
    }

    /* renamed from: a */
    private void m2134a(ClimateDataHcuType climateDataHcuType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (!z) {
            Log.d("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ClimateDataHcuType-isSameValue() -  set is not equal\nDB ConSet : " + this.mConSet + "\nHCU ConSet : " + climateDataHcuType.mConSet);
        }
        if (!z2) {
            Log.d("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ClimateDataHcuType-isSameValue() -  sHour is not equal\nDB ConHour : " + this.mConHour + "\nHCU ConHour : " + climateDataHcuType.mConHour);
        }
        if (!z3) {
            Log.d("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ClimateDataHcuType-isSameValue() -  sMin is not equal\nDB ConMin : " + this.mConMin + "\nHCU ConMin : " + climateDataHcuType.mConMin);
        }
        if (!z4) {
            Log.d("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ClimateDataHcuType-isSameValue() -  tempMD is not equal\nDB ConTempMD : " + this.mConTempMD + "\nHCU ConTempMD : " + climateDataHcuType.mConTempMD);
        }
        if (!z5) {
            Log.d("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ClimateDataHcuType-isSameValue() -  defog is not equal\nDB ConDefog : " + this.mConDefog + "\nHCU ConDefog : " + climateDataHcuType.mConDefog);
        }
    }

    /* renamed from: a */
    private boolean m2135a(ClimateDataHcuType climateDataHcuType) {
        boolean z = this.mConTempIdx == climateDataHcuType.mConTempIdx;
        if (!z) {
            Log.d("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ClimateDataHcuType-isSameValue() -  tempIdx is not equal\nDB ConTemp : " + this.mConTempIdx + "\nHCU ConTemp : " + climateDataHcuType.mConTempIdx);
        }
        return z;
    }

    public int[] getmConDay() {
        return this.mConDay;
    }

    public int getmConDefog() {
        return this.mConDefog;
    }

    public int getmConHour() {
        return this.mConHour;
    }

    public int getmConMin() {
        return this.mConMin;
    }

    public int getmConSet() {
        return this.mConSet;
    }

    public int getmConTempIdx() {
        return this.mConTempIdx;
    }

    public int getmConTempMD() {
        return this.mConTempMD;
    }

    public boolean isSameValue(ClimateDataHcuType climateDataHcuType) {
        boolean z = this.mConSet == climateDataHcuType.mConSet;
        boolean z2 = this.mConHour == climateDataHcuType.mConHour;
        boolean z3 = this.mConMin == climateDataHcuType.mConMin;
        boolean z4 = this.mConTempMD == climateDataHcuType.mConTempMD;
        boolean z5 = this.mConDefog == climateDataHcuType.mConDefog;
        boolean a = m2135a(climateDataHcuType);
        m2134a(climateDataHcuType, z, z2, z3, z4, z5);
        for (int i = 0; i < 7; i++) {
            if (this.mConDay[i] != climateDataHcuType.mConDay[i]) {
                Log.d("GreenCar", "GreenCar-- ===============================================");
                Log.d("GreenCar", "GreenCar-- ClimateDataHcuType-isSameValue() - mConDay is not equal");
                return false;
            }
        }
        return z && z2 && z3 && z4 && z5 && a;
    }

    public void setHcuSendData(int i, int i2, int i3, int[] iArr, int i4, int i5, int i6) {
        this.mConSet = i;
        this.mConMin = i2;
        this.mConHour = i3;
        this.mConDay = iArr;
        this.mConTempMD = i4;
        this.mConDefog = i5;
        this.mConTempIdx = i6;
    }

    public void setmConDay(int[] iArr) {
        this.mConDay = iArr;
    }

    public void setmConDefog(int i) {
        this.mConDefog = i;
    }

    public void setmConHour(int i) {
        this.mConHour = i;
    }

    public void setmConMin(int i) {
        this.mConMin = i;
    }

    public void setmConSet(int i) {
        this.mConSet = i;
    }

    public void setmConTempIdx(int i) {
        this.mConTempIdx = i;
    }

    public void setmConTempMD(int i) {
        this.mConTempMD = i;
    }
}
