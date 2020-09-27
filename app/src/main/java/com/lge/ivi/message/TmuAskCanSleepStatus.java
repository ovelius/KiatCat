package com.lge.ivi.message;

import android.os.Parcel;

import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuAskCanSleepStatus extends IVIMessage {
    private static final String TAG = "TmuAskCanSleepStatus";

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMU_ASK_CAN_SLEEP_STATUS.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len == 0) {
            return true;
        }
        return false;
    }

    public byte[] compose() {
        return null;
    }

    public String toString() {
        return "<TmuAskCanSleepStatus>";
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
