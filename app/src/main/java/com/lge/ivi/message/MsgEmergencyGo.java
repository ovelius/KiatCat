package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class MsgEmergencyGo extends IVIMessage {
    public byte[] compose() {
        return new byte[1];
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.MSG_EMERGENCY_GO.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
    }

    public boolean parse(byte[] bArr, int i) {
        if (i == 1) {
            return true;
        }
        Log.e("MsgEmergencyGo", "Invalid data size. Expects 1, but " + bArr.length + " is given");
        return false;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<MsgEmergencyGo(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.MSG_EMERGENCY_GO.getID()));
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
