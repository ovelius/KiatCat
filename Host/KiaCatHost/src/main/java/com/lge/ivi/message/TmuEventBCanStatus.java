package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuEventBCanStatus extends IVIMessage {
    private static final String TAG = "TmuEventBCanStatus";
    public int networkStatus = -1;

    public static final class NetworkStatus {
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

    public TmuEventBCanStatus setNetworkStatus(int value) {
        this.networkStatus = value;
        return this;
    }

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_EVENT_B_CAN_STATUS.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 1) {
            Log.e(TAG, "Invalid data size. Expects 1, but " + b.length + " is given");
            return false;
        }
        this.networkStatus = (b[0] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.networkStatus & 255)};
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuEventBCanStatus(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_EVENT_B_CAN_STATUS.getID()));
        sbuf.append("): networkStatus=0x");
        sbuf.append(Integer.toHexString(this.networkStatus));
        sbuf.append("(");
        sbuf.append(NetworkStatus.valueToString(this.networkStatus));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.networkStatus);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.networkStatus = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuEventBCanStatus m = (TmuEventBCanStatus) iviMessage;
            if (m.networkStatus >= 0) {
                this.networkStatus = m.networkStatus;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.networkStatus = 0;
    }
}
