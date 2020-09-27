package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviE00 extends IVIMessage {
    public byte[] compose() {
        return new byte[8];
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_E_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
    }

    public boolean parse(byte[] bArr, int i) {
        if (i == 8) {
            return true;
        }
        Log.e("HuNaviE00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
        return false;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviE00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_E_00.getID()));
        stringBuffer.append("): ");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }
}
