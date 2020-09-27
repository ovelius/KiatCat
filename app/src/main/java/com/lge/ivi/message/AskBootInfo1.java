package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskBootInfo1 extends IVIMessage {
    public byte[] compose() {
        return new byte[255];
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_BOOT_INFO_1.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
    }

    public boolean parse(byte[] bArr, int i) {
        if (i == 255) {
            return true;
        }
        Log.e("AskBootInfo1", "Invalid data size. Expects 255, but " + bArr.length + " is given");
        return false;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskBootInfo1(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_BOOT_INFO_1.getID()));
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
