package com.lge.ivi.message;

import com.lge.ivi.IVIMessage;
import android.os.Parcel;
import com.lge.ivi.eIVIMessage;

public final class EtcWatchdogSetResponse extends IVIMessage {
    private static final String TAG = "EtcWatchdogSetResponse";

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_WATCHDOG_SET_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        return true;
    }

    public byte[] compose() {
        return null;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<EtcWatchdogSetResponse(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.ETC_WATCHDOG_SET_RESPONSE.getID()));
        sbuf.append("): ");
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
