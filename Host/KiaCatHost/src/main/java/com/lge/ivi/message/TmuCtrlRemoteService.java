package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuCtrlRemoteService extends IVIMessage {
    private static final String TAG = "TmuCtrlRemoteService";
    public int canSignalInfo = -1;
    public int data = -1;

    public static final class CanSignalInfo {
        public static final int BCAN_WAKE_UP = 6;
        public static final int DOOR_LOCK = 1;
        public static final int DOOR_UNLOCK = 2;
        public static final int HAZARD = 4;
        public static final int PANIC = 3;
        public static final int TELE_CRANKING = 0;
        public static final int TELE_HEATING = 5;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "TELE_CRANKING";
                case 1:
                    return "DOOR_LOCK";
                case 2:
                    return "DOOR_UNLOCK";
                case 3:
                    return "PANIC";
                case 4:
                    return "HAZARD";
                case 5:
                    return "TELE_HEATING";
                case 6:
                    return "BCAN_WAKE_UP";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public TmuCtrlRemoteService setCanSignalInfo(int value) {
        this.canSignalInfo = value;
        return this;
    }

    public TmuCtrlRemoteService setData(int value) {
        this.data = value;
        return this;
    }

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_CTRL_REMOTE_SERVICE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 2) {
            Log.e(TAG, "Invalid data size. Expects 2, but " + b.length + " is given");
            return false;
        }
        this.canSignalInfo = (b[0] >>> 0) & 255;
        this.data = (b[1] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.canSignalInfo & 255), (byte) (this.data & 255)};
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuCtrlService(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_CTRL_REMOTE_SERVICE.getID()));
        sbuf.append("): canSignalInfo=0x");
        sbuf.append(Integer.toHexString(this.canSignalInfo));
        sbuf.append("(");
        sbuf.append(CanSignalInfo.valueToString(this.canSignalInfo));
        sbuf.append("), data=0x");
        sbuf.append(Integer.toHexString(this.data));
        sbuf.append(">");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.canSignalInfo);
        out.writeInt(this.data);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.canSignalInfo = in.readInt();
        this.data = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuCtrlRemoteService m = (TmuCtrlRemoteService) iviMessage;
            if (m.canSignalInfo >= 0) {
                this.canSignalInfo = m.canSignalInfo;
            }
            if (m.data >= 0) {
                this.data = m.data;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.canSignalInfo = 0;
        this.data = 0;
    }
}
