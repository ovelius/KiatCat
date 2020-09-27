package com.lge.ivi.message;

import android.os.Parcel;

import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskPowerModeRequest extends IVIMessage {
    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_POWER_MODE_REQUEST.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        return false;
    }

    public byte[] compose() {
        return null;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<AskPowerModeRequest(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.ASK_POWER_MODE_REQUEST.getID()));
        sbuf.append("):>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
    }

    public IVIMessage update(IVIMessage iviMessage) {
        return this;
    }

    public void loadDefaults() {
    }
}
