package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuAskBcmArmStatusResponse extends IVIMessage {
    private static final String TAG = "TmuAskBcmArmStatusResponse";
    public int cBAlarmState = -1;

    public static final class CBAlarmState {
        public static final int BCM_ARM = 2;

        public static String valueToString(int value) {
            switch (value) {
                case 2:
                    return "BCM_ARM";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public TmuAskBcmArmStatusResponse setCBAlarmState(int value) {
        this.cBAlarmState = value;
        return this;
    }

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_ASK_BCM_ARM_STATUS_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 1) {
            Log.e(TAG, "Invalid data size. Expects 1, but " + len + " is given");
            return false;
        }
        this.cBAlarmState = (b[0] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.cBAlarmState & 255)};
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuAskBcmArmStatusResponse(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_ASK_BCM_ARM_STATUS_RESPONSE.getID()));
        sbuf.append("): cBAlarmState=0x");
        sbuf.append(Integer.toHexString(this.cBAlarmState));
        sbuf.append("(");
        sbuf.append(CBAlarmState.valueToString(this.cBAlarmState));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.cBAlarmState);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.cBAlarmState = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuAskBcmArmStatusResponse m = (TmuAskBcmArmStatusResponse) iviMessage;
            if (m.cBAlarmState >= 0) {
                this.cBAlarmState = m.cBAlarmState;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.cBAlarmState = 0;
    }
}
