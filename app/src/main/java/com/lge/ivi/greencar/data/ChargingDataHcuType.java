package com.lge.ivi.greencar.data;

import android.content.Context;
import android.util.Log;

public class ChargingDataHcuType {
    public int[] mCharDay;
    public int mCharEHour;
    public int mCharEMin;
    public int mCharMode;
    public int mCharSHour;
    public int mCharSMin;
    public int mCharSet;
    public int mCharStopData;
    public int mCharStopOpt;
    public long mCurrentTime;

    public ChargingDataHcuType() {
        this.mCharDay = new int[]{0, 0, 0, 0, 0, 0, 0};
    }

    public ChargingDataHcuType(int i, int i2, int i3, int i4, int i5, int i6, int[] iArr, int i7, int i8) {
        this.mCharSet = i;
        this.mCharMode = i2;
        this.mCharSHour = i3;
        this.mCharSMin = i4;
        this.mCharEHour = i5;
        this.mCharEMin = i6;
        this.mCharDay = iArr;
        this.mCharStopOpt = i7;
        this.mCharStopData = i8;
    }

    /* renamed from: a */
    private void m2131a(ChargingDataHcuType chargingDataHcuType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        if (!z) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-isSameValue() -  set is not equal\nDB CharSet : " + this.mCharSet + "\nHCU CharSet : " + chargingDataHcuType.mCharSet);
        }
        if (!z2) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-isSameValue() -  mode is not equal\nDB mode : " + this.mCharMode + "\nHCU mode : " + chargingDataHcuType.mCharMode);
        }
        if (!z3) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-isSameValue() -  sHour is not equal\nDB CharSHour : " + this.mCharSHour + "\nHCU CharSHour : " + chargingDataHcuType.mCharSHour);
        }
        if (!z4) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-isSameValue() -  sMin is not equal\nDB CharSMin : " + this.mCharSMin + "\nHCU CharSMin : " + chargingDataHcuType.mCharSMin);
        }
        if (!z5) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-isSameValue() -  eHour is not equal\nDB CharEHour : " + this.mCharEHour + "\nHCU CharEHour : " + chargingDataHcuType.mCharEHour);
        }
        if (!z6) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-isSameValue() -  eMin is not equal\nDB CharEMin : " + this.mCharEMin + "\nHCU CharEMin : " + chargingDataHcuType.mCharEMin);
        }
        if (!z7) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-isSameValue() -  stopOpt is not equal\nDB CharStopOpt : " + this.mCharStopOpt + "\nHCU CharStopOpt : " + chargingDataHcuType.mCharStopOpt);
        }
        if (!z8) {
            Log.e("GreenCar", "GreenCar-- ===============================================");
            Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-isSameValue() -  sData is not equal\nDB CharStopData : " + this.mCharStopData + "\nHCU CharStopData : " + chargingDataHcuType.mCharStopData);
        }
    }

    /* renamed from: a */
    private boolean m2132a(Context context, ChargingDataHcuType chargingDataHcuType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str) {
        for (int i = 0; i < 7; i++) {
            if (this.mCharDay[i] != chargingDataHcuType.mCharDay[i]) {
                Log.e("GreenCar", "GreenCar-- ===============================================");
                Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-isSameValue() - mCharDay is not equal");
                return false;
            }
        }
        if (z && z3 && z4 && z5) {
            return m2133a(context, z6, z7, z8, z2, str);
        }
        Log.d("GreenCar", "GreenCar-- ChargingDataHcuType-checkSame() -  return false");
        return false;
    }

    /* renamed from: a */
    private boolean m2133a(Context context, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        if (this.mCharStopOpt == 1) {
            if (!z) {
                Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-checkStopOpt() -  return false");
                return false;
            }
        } else if (!z2 || !z3) {
            Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-checkStopOpt() -  return false");
            return false;
        }
        if (!str.equals("PHEV") || z4) {
            Log.d("GreenCar", "GreenCar-- ChargingDataHcuType-checkStopOpt() -  return true");
            return true;
        }
        Log.e("GreenCar", "GreenCar-- ChargingDataHcuType-checkStopOpt() -  return false");
        return false;
    }

    public int[] getmCharDay() {
        return this.mCharDay;
    }

    public int getmCharEHour() {
        return this.mCharEHour;
    }

    public int getmCharEMin() {
        return this.mCharEMin;
    }

    public int getmCharMode() {
        return this.mCharMode;
    }

    public int getmCharSHour() {
        return this.mCharSHour;
    }

    public int getmCharSMin() {
        return this.mCharSMin;
    }

    public int getmCharSet() {
        return this.mCharSet;
    }

    public int getmCharStopData() {
        return this.mCharStopData;
    }

    public int getmCharStopOpt() {
        return this.mCharStopOpt;
    }

    public long getmCurrentTime() {
        return this.mCurrentTime;
    }

    public boolean isSameValue(Context context, ChargingDataHcuType chargingDataHcuType, String str) {
        boolean z = this.mCharSet == chargingDataHcuType.mCharSet;
        boolean z2 = this.mCharMode == chargingDataHcuType.mCharMode;
        boolean z3 = this.mCharSHour == chargingDataHcuType.mCharSHour;
        boolean z4 = this.mCharSMin == chargingDataHcuType.mCharSMin;
        boolean z5 = this.mCharEHour == chargingDataHcuType.mCharEHour;
        boolean z6 = this.mCharEMin == chargingDataHcuType.mCharEMin;
        boolean z7 = this.mCharStopOpt == chargingDataHcuType.mCharStopOpt;
        boolean z8 = this.mCharStopData == chargingDataHcuType.mCharStopData;
        m2131a(chargingDataHcuType, z, z2, z3, z4, z5, z6, z7, z8);
        return m2132a(context, chargingDataHcuType, z, z2, z3, z4, z7, z8, z5, z6, str);
    }

    public void setHcuSendData(int i, int i2, int i3, int i4, int i5, int i6, int[] iArr, int i7, int i8) {
        this.mCharSet = i;
        this.mCharMode = i2;
        this.mCharSHour = i3;
        this.mCharSMin = i4;
        this.mCharEHour = i5;
        this.mCharEMin = i6;
        this.mCharDay = iArr;
        this.mCharStopOpt = i7;
        this.mCharStopData = i8;
    }

    public void setmCharDay(int[] iArr) {
        this.mCharDay = iArr;
    }

    public void setmCharEHour(int i) {
        this.mCharEHour = i;
    }

    public void setmCharEMin(int i) {
        this.mCharEMin = i;
    }

    public void setmCharMode(int i) {
        this.mCharMode = i;
    }

    public void setmCharSHour(int i) {
        this.mCharSHour = i;
    }

    public void setmCharSMin(int i) {
        this.mCharSMin = i;
    }

    public void setmCharSet(int i) {
        this.mCharSet = i;
    }

    public void setmCharStopData(int i) {
        this.mCharStopData = i;
    }

    public void setmCharStopOpt(int i) {
        this.mCharStopOpt = i;
    }

    public void setmCurrentTime(long j) {
        this.mCurrentTime = j;
    }
}
