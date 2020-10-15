package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class TmuEventRemoteServiceTeleHeat extends IVIMessage {
    private static final String TAG = "TmuEvteServiceTeleHeat";
    public int canSignalInfo = -1;
    public int data = -1;

    public static final class CanSignalInfo {
        public static final int C_DefoggerRly = 0;
        public static final int C_StrgWhlHeatedState = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "C_DefoggerRly";
                case 1:
                    return "C_StrgWhlHeatedState";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class Data {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f347ON = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return MetaInfo.EXTRA_DISP_TYPE_ON;
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public TmuEventRemoteServiceTeleHeat setCanSignalInfo(int value) {
        this.canSignalInfo = value;
        return this;
    }

    public TmuEventRemoteServiceTeleHeat setData(int value) {
        this.data = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMU_EVENT_REMOTE_SERVICE_TELE_HEAT.getID();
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
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_EVENT_REMOTE_SERVICE_TELE_HEAT.getID()));
        sbuf.append("): canSignalInfo=0x");
        sbuf.append(Integer.toHexString(this.canSignalInfo));
        sbuf.append("(");
        sbuf.append(CanSignalInfo.valueToString(this.canSignalInfo));
        sbuf.append("), data=0x");
        sbuf.append(Integer.toHexString(this.data));
        sbuf.append("(");
        sbuf.append(Data.valueToString(this.data));
        sbuf.append(")>");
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
            TmuEventRemoteServiceTeleHeat m = (TmuEventRemoteServiceTeleHeat) iviMessage;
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
