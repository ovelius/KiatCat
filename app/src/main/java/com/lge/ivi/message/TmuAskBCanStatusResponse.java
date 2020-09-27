package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuAskBCanStatusResponse extends IVIMessage {
    private static final String TAG = "TmuAskatusResponse";
    public int statusBCan = -1;

    public static final class StatusBCan {
        public static final int NETWORK_ERROR = 1;
        public static final int NETWORK_NORMAL = 0;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NETWORK_NORMAL";
                case 1:
                    return "NETWORK_ERROR";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public TmuAskBCanStatusResponse setStatusBCan(int value) {
        this.statusBCan = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMU_ASK_B_CAN_STATUS_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 1) {
            Log.e(TAG, "Invalid data size. Expects 1, but " + b.length + " is given");
            return false;
        }
        this.statusBCan = (b[0] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.statusBCan & 255)};
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuAskBCanStatusResponse(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_ASK_B_CAN_STATUS_RESPONSE.getID()));
        sbuf.append("): statusBCan=0x");
        sbuf.append(Integer.toHexString(this.statusBCan));
        sbuf.append("(");
        sbuf.append(StatusBCan.valueToString(this.statusBCan));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.statusBCan);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.statusBCan = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuAskBCanStatusResponse m = (TmuAskBCanStatusResponse) iviMessage;
            if (m.statusBCan >= 0) {
                this.statusBCan = m.statusBCan;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.statusBCan = 0;
    }
}
