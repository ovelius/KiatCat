package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuAskRemoteEvPhevCanData extends IVIMessage {
    private static final String TAG = "TmuEvPhevCanData";

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMU_ASK_REMOTE_EV_PHEV_CAN_DATA.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len == 0) {
            return true;
        }
        Log.e(TAG, "Invalid data size. Expects 0, but " + b.length + " is given");
        return false;
    }

    public byte[] compose() {
        return null;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuAskRemoteEvPhevCanData(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_ASK_REMOTE_EV_PHEV_CAN_DATA.getID()));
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
