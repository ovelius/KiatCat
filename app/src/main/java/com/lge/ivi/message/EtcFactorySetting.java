package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcFactorySetting extends IVIMessage {
    public byte[] compose() {
        return null;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_FACTORY_SETTING.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
    }

    public boolean parse(byte[] bArr, int i) {
        if (i == 0) {
            return true;
        }
        Log.e("EtcFactorySetting", "Invalid data size. Expects 0, but " + bArr.length + " is given");
        return false;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcFactorySetting(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_FACTORY_SETTING.getID()));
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
